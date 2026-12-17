# 寮アプリ バックエンド

Java（Spring Boot 4.2 / Java 25）＋ Oracle Database 23ai Free（Docker）

| 役割 | 使っているもの |
| --- | --- |
| ビルド | Gradle（`gradlew` 同梱なのでインストール不要） |
| DB アクセス | Spring Data JPA |
| テーブル作成 | Flyway（`src/main/resources/db/migration` の SQL） |
| ログイン | Spring Security（Cookie セッション） |

## 動かし方

Docker Desktop を起動しておく。

```sh
# 1. Oracle を起動（初回はイメージのダウンロードで数分かかる）
docker compose up -d
docker compose ps        # STATUS が (healthy) になれば準備完了

# 2. アプリを起動（http://localhost:8080）
./gradlew bootRun        # Windows の PowerShell では .\gradlew bootRun

# 3. 動作確認
curl http://localhost:8080/api/health
# → {"status":"ok","database":"2026-12-17T13:30:00"}
```

## Oracle に直接つなぐ

| 項目 | 値 |
| --- | --- |
| ホスト / ポート | localhost / 1521 |
| サービス名 | FREEPDB1 |
| ユーザー / パスワード | dormapp / dormapp |

```sh
docker exec -it back-end-oracle-1 sqlplus dormapp/dormapp@FREEPDB1
```

## 止める・消す

```sh
docker compose down      # 止める（データは残る）
docker compose down -v   # データも消して、まっさらにする
```
