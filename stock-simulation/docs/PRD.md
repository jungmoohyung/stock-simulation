# 주식 모의 투자 프로그램 - 요구사항 명세서 (PRD)

## 1. 프로젝트 개요
- **프로젝트명**: stock-simulation
- **목적**: 1,000만원 시드머니 기반 주식 모의 투자 프로그램
- **빌드 시스템**: Gradle (Kotlin DSL)
- **언어**: Java 17

## 2. 핵심 기능

### 2.1 포트폴리오 관리
- 초기 시드머니 10,000,000원 설정
- 보유 종목 목록, 평균 매입가, 현재가, 수익률 조회
- 총 자산 (현금 + 보유 주식 평가액) 실시간 계산

### 2.2 주식 매매
- 종목별 매수 (수량 지정)
- 종목별 매도 (수량 지정)
- 매매 시 잔고/보유수량 유효성 검증

### 2.3 종목 검색
- 종목명/코드 기반 검색
- 실시간 주식 API 연동 (현재가, 전일대비, 등락률)

### 2.4 시세 조회
- 일별 시세 데이터 조회
- 주요 지표 표시 (시가, 고가, 저가, 종가, 거래량)

## 3. 기술 스택
| 구분 | 선택 |
|------|------|
| 언어 | Java 17 |
| 빌드 | Gradle 8.11 (Kotlin DSL) |
| HTTP | OkHttp 4.12 |
| JSON | Gson 2.11 |
| 테스트 | JUnit 5 |

## 4. 패키지 구조 (예정)
```
com.stocksim
├── Main.java              # 엔트리 포인트
├── model/                 # 도메인 모델 (Stock, Portfolio, Trade)
├── service/               # 비즈니스 로직 (TradingService, PortfolioService)
├── api/                   # 주식 API 클라이언트
└── ui/                    # CLI 사용자 인터페이스
```

## 5. Gradle 빌드 구조
```
stock-simulation/
├── build.gradle.kts       # 빌드 설정
├── settings.gradle.kts    # 프로젝트 설정
├── gradlew / gradlew.bat  # Wrapper 스크립트
├── gradle/wrapper/        # Wrapper JAR & properties
├── src/main/java/         # 프로덕션 소스
├── src/main/resources/    # 리소스 파일
├── src/test/java/         # 테스트 소스
└── src/test/resources/    # 테스트 리소스
```

## 6. 빌드/실행 명령어
```bash
./gradlew build       # 빌드
./gradlew test        # 테스트
./gradlew run         # 실행
./gradlew clean       # 클린
```
