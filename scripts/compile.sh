#!/usr/bin/env bash
# 모든 연습 코드가 컴파일되는지 확인한다. 로컬과 GitHub Actions에서 같이 쓴다.
set -euo pipefail
cd "$(dirname "$0")/.."

out=$(mktemp -d "${TMPDIR:-/tmp}/java-study.XXXXXX")
trap 'rm -rf "$out"' EXIT

# src: study(예제)와 practice(실습)가 패키지로 나뉘어 있어 한 번에 컴파일
find src -name '*.java' > "$out/sources.txt"
if [ -s "$out/sources.txt" ]; then
  javac -encoding UTF-8 -Xlint:all -d "$out/src" @"$out/sources.txt"
  echo "src: $(wc -l < "$out/sources.txt" | tr -d ' ')개 파일 컴파일 성공"
fi

# algo: 문제마다 Main/Solution 이름이 겹치므로 폴더별로 따로 컴파일
count=0
while IFS= read -r dir; do
  javac -encoding UTF-8 -d "$out/algo/$dir" "$dir"/*.java
  count=$((count + 1))
done < <(find algo -name '*.java' -exec dirname {} \; | sort -u)
echo "algo: ${count}개 문제 컴파일 성공"
