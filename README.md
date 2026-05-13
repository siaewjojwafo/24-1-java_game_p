# Game Development Project
<img width="932" height="368" alt="image" src="https://github.com/user-attachments/assets/4b315d5a-5424-43d4-9140-97b167569e2f" />

## Overview
Java 기반으로 개발한 게임 프로젝트로, 팀 프로젝트 형태로 진행되었습니다.

## Role
- 팀장
- UI 및 화면 구성 담당
- 게임 로직 개선 및 기능 구현

## Tech Stack
- Java
- Swing (GUI)

## Key Features
- 시작 / 실행 / 종료 화면 분리
- 플레이어 이름 입력 기능
- 일시정지 및 게임 제어 기능
- 화면 전환 기능 (CardLayout 사용)

## Contribution

### 1. 게임 구조 및 로직 개선
- 기존 run 메소드의 while(true) 구조를 boolean 변수(running)으로 변경하여 게임 제어 가능하도록 개선
- 게임 상태 제어를 위한 메소드 구현:
  - stopGame()
  - restartGame()
  - continueGame()
  - resetGame()
- 생성자를 수정하여 초기값 설정 및 게임 초기화 로직 개선

### 2. UI 및 화면 구성
- CardLayout을 활용하여 시작(Start), 실행(Run), 종료(End) 화면 전환 구조 설계
- 각 화면 패널 기능 구현:
  - Start 화면: 플레이어 이름 입력, 시작 버튼, 게임 설명 버튼
  - Run 화면: 플레이어 이름 표시, 일시정지 버튼
  - End 화면: 시작 화면 이동 및 게임 종료 버튼

### 3. 사용자 인터랙션 기능 구현
- 일시정지 시 별도의 JFrame을 생성하여:
  - 재시작
  - 게임 종료
  - 계속하기 기능 제공

### 4. UI 디자인 및 배치
- FlowLayout을 활용한 버튼 배치 구성
- 배경 이미지 직접 제작 및 적용
- 버튼 아이콘 및 UI 요소 디자인

### 5. 기타 기능
- 게임 종료 및 화면 전환을 위한 showEndC() 메소드 구현
- paintComponent 오버라이딩을 통한 배경 이미지 렌더링

## Result
- 팀 프로젝트로 게임 구현 완료
- UI/UX 및 게임 흐름 제어를 개선하여 사용자 경험 향상
