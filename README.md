# 하루표

하루표는 사용자가 일정과 매일 반복하는 루틴을 관리하고 관심 있는 치지직 채널의 방송 정보를 확인하는 웹 애플리케이션입니다. 이 저장소는 하루표의 **애플리케이션 워크로드**와 로컬 Docker Compose 실행 설정을 담고 있습니다.

## 구성

- **WEB:** Apache HTTP Server가 정적 화면을 제공하고 API 요청을 WAS로 전달합니다.
- **WAS:** Java 21과 Spring Boot로 로그인, 일정, 루틴, 방송 관련 기능을 처리합니다.
- **DB:** MySQL 8.0에 사용자 데이터와 Spring Session JDBC 세션을 저장합니다.
- **Compose:** 세 서비스를 네트워크로 연결하고 MySQL 데이터는 Docker 볼륨에 보관합니다.

```text
브라우저 → Apache WEB → Spring Boot WAS → MySQL
                                            ↓
                                       Docker 볼륨
```

## 디렉터리

| 경로 | 내용 |
| --- | --- |
| `web/` | 정적 화면과 JavaScript |
| `was/app/` | Spring Boot 소스, Maven 설정과 테스트 |
| `was/app/src/main/resources/db/migration/` | DB 테이블 SQL (Flyway 버전 파일) |
| `apache-backend/` | WEB Dockerfile과 프록시 설정 |
| `springboot-backend/` | WAS 멀티 스테이지 Dockerfile |
| `docker-compose.yml` | 로컬 실행 설정 |

## 로컬 실행

Docker Engine과 Docker Compose가 필요합니다. 실행하기 전에 셸 환경 변수 `DB_PASSWORD`와 `DB_ROOT_PASSWORD`를 각각 안전하게 설정하세요. 실제 암호, API 키, 토큰을 소스나 Git 기록에 넣지 마세요. 필요에 따라 `DB_NAME`, `DB_USER`를 설정할 수 있습니다.

```bash
docker compose up -d --build
docker compose ps
```

기본 접속 주소는 `http://localhost:8080`입니다. DB 테이블은 WAS가 시작할 때 Flyway가 만듭니다. 아직 적용되지 않은 버전의 SQL만 한 번씩 실행하고, 적용 기록은 DB의 `flyway_schema_history` 테이블에 남습니다. 따라서 SQL을 직접 실행할 필요가 없고, 테이블을 바꿀 때는 `V6__설명.sql`처럼 다음 번호의 파일을 추가합니다. 이미 적용된 파일은 수정하지 마세요. Flyway 도입 전에 SQL을 직접 적용한 DB는 V3까지 적용된 것으로 보고 V4부터 실행합니다. WAS의 DB 계정에는 테이블 생성·변경 권한이 필요합니다. Compose 볼륨을 삭제하면 DB 데이터도 삭제될 수 있으므로 주의하세요.

## Docker Hub 자동 배포

`main`에 WEB 또는 WAS 관련 파일이 푸시되면 GitHub Actions(`.github/workflows/docker-publish.yml`)가 WAS 테스트를 실행합니다. 테스트를 통과하면 `muan0114/harupyo-web`, `muan0114/harupyo-was` 이미지를 빌드해 Docker Hub에 올립니다. 태그는 짧은 커밋 ID(예: `00ed297`)와 `latest`입니다. Pull Request에서는 테스트와 빌드만 하고 이미지는 올리지 않습니다.

저장소의 **Settings → Secrets and variables → Actions**에 아래 두 값을 등록해야 합니다.

| 이름 | 값 |
| --- | --- |
| `DOCKERHUB_USERNAME` | Docker Hub 사용자 이름 |
| `DOCKERHUB_TOKEN` | Docker Hub **Account settings → Personal access tokens**에서 만든 Read & Write 토큰 (비밀번호 아님) |

## 설정과 범위

- `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`는 DB 접속 설정입니다. Compose에서는 DB 호스트를 서비스 이름 `db`로 지정합니다.
- `CHZZK_CLIENT_ID`, `CHZZK_CLIENT_SECRET` 등은 필요한 환경에서 별도로 설정하며, 실제 값은 포함하지 않습니다. 방송 연동의 동작과 외부 API 접근은 별도로 확인해야 합니다.
- 이 실행 설정은 로컬 시험용 HTTP 구성입니다. 공개 서비스 운영 전에는 HTTPS, 네트워크 접근 제어, DB 연결 보안과 백업·복원 등을 별도로 구성해야 합니다.
- AWS 리소스, 실습 기록, 계정 정보, 사용자 데이터와 기존 환경 변수 파일은 포함하지 않습니다.
