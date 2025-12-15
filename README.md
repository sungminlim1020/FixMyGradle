# FixMyGradle 🤖🛠️

Gradle 빌드 에러를 입력하면  
AI(OpenAI API)가 원인을 분석하고 해결 방법을 단계별로 설명해주는  
Android 애플리케이션입니다.

---

## 📱 앱 소개

**FixMyGradle**은 Android 개발 중 자주 발생하는  
Gradle 빌드 오류를 AI에게 전달하여  
사람이 이해하기 쉬운 해결 방법을 제공하는 도우미 앱입니다.

---

## ✨ 주요 기능

- Gradle 에러 로그 입력
- OpenAI API를 이용한 오류 분석
- 해결 방법 단계별 텍스트 출력
- 로딩 상태 표시 (ProgressBar)

---

## 🛠️ 기술 스택

- **Language**: Kotlin
- **UI**: XML + View 기반
- **Network**: OkHttp
- **AI API**: OpenAI Responses API
- **Build**: Gradle (KTS)
- **Target SDK**: 35

---

## 📂 프로젝트 구조

app
└── src
└── main
├── java
│ └── com.example.fixmygradle
│ ├── MainActivity.kt
│ └── network
│ └── OpenAIClient.kt
└── res

yaml
코드 복사

---



### `local.properties` 파일에 아래 내용 추가

OPENAI_API_KEY=발급받은_API_KEY

yaml
코드 복사

---

## ▶️ 실행 방법

1. 프로젝트 클론
2. `local.properties`에 OpenAI API Key 추가
3. Android Studio에서 실행
4. Gradle 에러 로그 입력 후 **AI로 해결하기** 버튼 클릭

---
### 1️⃣ 앱 실행 화면

![홈 화면](screenshots/01_home.png)

- FixMyGradle 메인 화면
- Gradle 에러 로그 입력 대기 상태
md
코드 복사
### 2️⃣ Gradle 에러 입력

![에러 입력](screenshots/02_input_error.png)

- Android Studio에서 발생한 Gradle 오류 로그를 입력
- 실제 빌드 에러 그대로 복사하여 사용
md
코드 복사
### 3️⃣ AI 분석 중

![AI 분석](screenshots/03_analyzing.png)

- OpenAI API를 이용한 오류 분석
- 네트워크 요청 중 로딩 상태 표시
md
코드 복사
### 4️⃣ 해결 방법 출력

![결과](screenshots/04_result.png)

- 오류 원인 요약
- 단계별 해결 방법 제시
## 📌 주의 사항

- API Key가 없으면 분석 기능이 동작하지 않습니다.
- 네트워크 상태에 따라 응답 시간이 길어질 수 있습니다.
