# AI Learning App (AI学習管理システム)

## プロジェクト概要
新卒エンジニアとしてAI事業への配属を目指し、AIの基礎知識（LLM/RAG等）の習得と、モダンなJava開発スキルの向上を目的に開発した自己学習管理アプリです。

## 開発の背景と目的
- **AI知識の体系的習得:** 機械学習の基礎から最新のRAG、ベクトル検索まで20個の単元を自作し、完走することを目標としました。
- **技術スキルの証明:** Java (Spring Boot) と PostgreSQL を使用したWebアプリケーションのフルスタックな開発経験を積むため。

## 使用技術
- **Language:** Java 21
- **Framework:** Spring Boot 4.0.6
- **Database:** PostgreSQL
- **Template Engine:** Thymeleaf
- **Build Tool:** Gradle

## 主な機能
- **教材一覧表示:** 20のAI学習カリキュラムをDBから取得し一覧表示
- **教材詳細・学習完了機能:** 学習内容の閲覧と、完了フラグ（タイムスタンプ）の記録
- **学習履歴管理:** 完了した項目を時系列で表示し、自身の進捗を可視化

## 起動方法
1. PostgreSQLにて `ai_learning_db` (または `postgres`) データベースを作成
2. `src/main/resources/application.properties` のDB接続情報を設定
3. `./gradlew bootRun` にて起動
4. `http://localhost:8080` にアクセス
