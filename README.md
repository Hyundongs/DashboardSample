# Jetson Orin Dashboard Sample

Jetson Orin 보드 모니터링을 위한 안드로이드 대시보드 애플리케이션 샘플입니다. 
원격 연결을 위한 IP 설정 화면부터 상세 시스템 정보 확인까지 가능한 다기능 대시보드를 제공합니다.

## 주요 기능

*   **IP 연결 화면 (Connect Screen)**: Jetson Orin 보드의 IP 주소를 입력하여 연결을 시도합니다. (시뮬레이션 포함)
*   **시스템 모니터링 (Device Info)**: CPU 사용률, 메모리 점유율, 네트워크 트래픽 상태를 실시간으로 확인합니다.
*   **프로세스 정보 (Process Info)**: 시스템에서 실행 중인 주요 프로세스 목록과 자원 소모량을 확인합니다.
*   **센서 및 모터 (Sensor Info)**: 10개의 모터 상태(속도, 온도) 및 IMU(Roll, Pitch, Yaw) 데이터를 모니터링합니다.
*   **시스템 속성 (Properties)**: 주요 시스템 설정 값들을 카드 형태로 제공합니다.
*   **카메라 스트리밍 (Camera)**: Jetson Orin으로부터의 시뮬레이션 카메라 피드를 제공합니다.

## 기술 스택

*   **Language**: Kotlin
*   **UI Framework**: Jetpack Compose (Modern Declarative UI)
*   **Navigation**: Jetpack Navigation Compose & Material3 Adaptive Navigation Suite
*   **Architecture**: MVVM Pattern (ViewModel + StateFlow)

## 빌드 및 실행 방법

1.  Android Studio Ladybug 이상에서 프로젝트를 엽니다.
2.  Gradle Sync를 완료합니다.
3.  `./gradlew assembleDebug` 명령어로 빌드하거나 Studio의 Run 기능을 사용합니다.
