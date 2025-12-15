package com.example.fixmygradle

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fixmygradle.network.OpenAIClient
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ✅ 타입 정확히 잡기
        val btn = findViewById<Button>(R.id.btnFix)
        val tv = findViewById<TextView>(R.id.tvResult)
        val progress = findViewById<ProgressBar>(R.id.progress)
        val etError = findViewById<EditText>(R.id.etError)

        btn.setOnClickListener {
            val log = etError.text.toString()

            if (log.isBlank()) {
                tv.text = "❗ Gradle 에러 로그를 입력하세요"
                return@setOnClickListener
            }

            btn.isEnabled = false
            progress.visibility = View.VISIBLE
            tv.text = "AI 분석 중..."

            thread {
                val result = try {
                    OpenAIClient.fixGradle(errorLog = log)
                } catch (e: Exception) {
                    "에러 발생: ${e.message}"
                }

                runOnUiThread {
                    progress.visibility = View.GONE
                    btn.isEnabled = true
                    tv.text = result
                }
            }
        }
    }
}
