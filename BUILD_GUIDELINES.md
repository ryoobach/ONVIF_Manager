# ONVIF Manager 빌드 가이드

공통 기준은 [build_standard의 BUILD_GUIDELINES.md](https://github.com/ryoobach/build_standard/blob/main/BUILD_GUIDELINES.md)를 우선 적용합니다.

## 프로젝트 목표
Windows x64와 Android에서 카메라 초기 설정 및 녹화기 접속을 제공하는 통합 관리 도구입니다.
- 카메라 검색, 장치 정보 확인, IP/서브넷/게이트웨이 변경
- USB-C 유선 LAN 및 공유기 네트워크 지원
- ONVIF 우선, 제조사별 방식은 별도 어댑터로 확장
- 녹화기 1차 대상: 이지피스, Hikvision, TP-Link, Dahua
- 녹화기 실시간 보기와 녹화 재생은 제조사/모델별 지원 범위를 검증하며 단계적으로 구현

## 플랫폼 및 1차 테스트
- Android: Galaxy Tab A11 우선. POCO F1은 USB-C 이더넷 어댑터 도착 후 추가 테스트.
- Windows: x64 포터블 실행형
- 1차 카메라 테스트: ASECAM ONVIF PoE 카메라, 기본 IP 192.168.1.10, 초기 비밀번호 123456(변경 가능)

## 버전 정책
- 시작 버전: 0.01
- 빌드 시도마다 성공/실패와 관계없이 버전 0.01씩 증가
- Android versionCode도 매 시도마다 증가
- 두 플랫폼의 표시 버전과 배포 버전은 일치

## Android 서명키 — 영구 보존 필수
- 공통 Build Standard의 Android 서명키 영구 보존 규칙을 예외 없이 적용.
- 동일 applicationId: com.ryoobach.onvifmanager
- 동일 keystore/alias/certificate를 모든 업데이트에서 재사용.
- 키와 비밀번호는 GitHub Secrets에 보관하며 저장소에 평문 커밋 금지.
- 현재 첫 CI는 서명 Secrets가 아직 설정되지 않은 경우 테스트용 debug APK만 생성할 수 있습니다. 서명된 업데이트 배포 전에는 최초 release keystore를 안전하게 생성·백업하고 GitHub Secrets를 구성해야 합니다. 이후 키 교체/재생성 금지.

## 브랜딩
- 개발자 표기: `Ryoo Jaesang & ChoiPD`
- 공통 아이콘: 공통 Build Standard 저장소의 `js_choiPD_icon.png`를 사용. 앱 아이콘/정보 화면에도 같은 원본 적용.
- 공통 아이콘 원본을 임의로 다시 디자인하지 않음.

## 배포
- GitHub Actions에서 Android APK와 Windows x64 포터블 ZIP을 각각 생성.
- 성공 산출물은 Actions Artifacts에 보관하고 버전 태그 기반 GitHub Release에도 게시.
- 빌드 로그와 실패 원인/수정/검증을 저장소에 기록.

## 무조건 빌드 실행 규칙
- 사용자가 "빌드", "빌드하자", "빌드해"라고 요청하면 확인 질문이나 추가 대화 없이 즉시 빌드를 시작한다.
- 빌드가 실패해도 사용자에게 진행 여부를 묻거나 중단하지 않는다. 로그를 확인하고 원인을 수정한 뒤 다시 빌드한다.
- **모든 빌드가 성공할 때까지 자동으로 수정·재빌드를 반복한다.**
- 각 시도마다 버전을 0.01 증가시키고 Android versionCode도 함께 증가시킨다. 실패한 시도도 버전 증가 이력을 남긴다.
- 사용자에게는 불필요한 원인 설명이나 작업 허락을 요구하지 말고, 빌드 상태와 성공한 산출물만 간결하게 보고한다.
