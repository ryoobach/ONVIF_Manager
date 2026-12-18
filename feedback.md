# ONVIF Manager — 피드백 및 빌드 기록

## 2026-12-18 — 최초 프로젝트 구성
- 버전: 0.01
- 초기 구성: Android 앱 골격 및 Windows x64 WinForms 포터블 앱 골격
- 1차 Android 테스트 장비: Galaxy Tab A11
- POCO F1 테스트는 USB-C 이더넷 어댑터 도착 후 진행
- 다음 단계: 실제 ONVIF 검색/네트워크 설정 구현, 기존 공통 JS 아이콘 적용, Android release keystore를 안전하게 생성·보관하고 GitHub Secrets 연결

## 2026-12-18 — 빌드 시도 2 실패 분석 및 수정
- 시도 버전: 0.01
- Windows x64: 성공
- Android: 실패 — Java 컴파일 대상 1.8과 Kotlin 컴파일 대상 17이 일치하지 않음
- 수정: Java와 Kotlin 컴파일 타깃을 모두 17로 통일
- 다음 시도 버전: 0.02 (versionCode 2)
- 참고: 최초 Android release 서명키는 안전한 백업 및 GitHub Secrets 등록 후 모든 후속 릴리스에서 동일 키로 사용해야 함. 현재 workflow는 임시 debug 빌드이며, 정식 업데이트 배포용 서명 APK로 간주하지 않음.
