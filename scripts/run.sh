#!/usr/bin/env bash
# src 전체를 out/에 컴파일한 뒤 지정한 클래스를 실행한다.
# 사용법: ./scripts/run.sh practice.s00_oop.Zoo
set -euo pipefail
cd "$(dirname "$0")/.."

if [ $# -lt 1 ]; then
  echo "사용법: ./scripts/run.sh <패키지.클래스>  (예: practice.s00_oop.Zoo)" >&2
  exit 1
fi

find src -name '*.java' -print0 | xargs -0 javac -encoding UTF-8 -d out
java -cp out "$@"
