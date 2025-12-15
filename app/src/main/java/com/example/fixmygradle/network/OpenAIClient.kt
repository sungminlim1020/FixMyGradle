package com.example.fixmygradle.network

import com.example.fixmygradle.BuildConfig
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object OpenAIClient {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    fun fixGradle(errorLog: String): String {

        if (BuildConfig.OPENAI_API_KEY.isBlank()) {
            return "❌ API Key가 설정되지 않았습니다.\nlocal.properties를 확인하세요."
        }

        val bodyJson = JSONObject().apply {
            put("model", "gpt-4.1-mini")
            put(
                "input",
                "다음 Gradle 에러를 분석하고 해결 방법을 단계별로 설명해줘:\n$errorLog"
            )
        }

        val request = Request.Builder()
            .url("https://api.openai.com/v1/responses")
            .addHeader("Authorization", "Bearer ${BuildConfig.OPENAI_API_KEY}")
            .addHeader("Content-Type", "application/json")
            .post(bodyJson.toString().toRequestBody("application/json".toMediaType()))
            .build()

        client.newCall(request).execute().use { res ->

            val raw = res.body?.string() ?: return "❌ 응답 본문이 비어 있습니다."

            val root = JSONObject(raw)

            val output = root.optJSONArray("output") ?: return "❌ output 없음\n$raw"

            val result = StringBuilder()

            for (i in 0 until output.length()) {
                val obj = output.optJSONObject(i) ?: continue
                val content = obj.optJSONArray("content") ?: continue

                for (j in 0 until content.length()) {
                    val item = content.optJSONObject(j) ?: continue
                    if (item.optString("type") == "output_text") {
                        result.append(item.optString("text"))
                    }
                }
            }

            return result.toString().ifBlank {
                "⚠️ AI 응답은 왔지만 출력 텍스트가 없습니다.\n다시 시도해 주세요."
            }
        }
    }
}
