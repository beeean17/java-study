# Java Study

코딩테스트, 면접, 실무(Spring) 세 가지를 목표로 Java를 다시 공부하는 저장소.

## 진행 방식

1. **공부**: 짧은 설명을 듣고 `src/study`의 예제 코드를 읽고 실행해 본다.
2. **실습**: `src/practice`의 TODO가 있는 파일을 직접 채우고, 실행해 보고 리뷰를 받는다.
3. **모르는 것**: 막힌 것은 바로 [모르는 것](docs/unknown.md)에 적는다.
4. **정리**: 주제가 끝나면 [공부한 것](docs/learned) 노트와 [면접 질문](docs/interview.md)에 내 말로 적는다.
5. 2단계부터는 그날 배운 자료구조를 쓰는 코딩테스트 문제를 1~2개 푼다.

## 로드맵

단계 이름(`s00_oop` 등)은 `src/study`, `src/practice`, `docs/learned`에서 같은 이름으로 쓴다.

### 0단계: 객체지향 기초 (`s00_oop`)

- [x] 다형성, 추상 클래스, 인터페이스
- [x] static / final
- [x] List, Set
- [x] equals / hashCode

### 0.5단계: 기초 점검 (`s00_basics`)

- [ ] 기본형과 참조형, `==`와 `equals`
- [ ] 정수 범위와 오버플로
- [ ] 배열 (2차원, 정렬, 복사)
- [ ] 문자열 다루기
- [ ] Wrapper와 오토박싱
- [ ] this / super, 오버로딩과 오버라이딩, 접근 제어자
- [ ] 입력 처리 (Scanner, BufferedReader)

### 1단계: 컬렉션 마무리 (`s01_collections`)

- [ ] HashMap (hashCode 복습 포함)
- [ ] Deque, PriorityQueue
- [ ] 정렬: Comparable, Comparator

### 2단계: 언어 기본기 (`s02_core`)

- [ ] 예외 처리
- [ ] 제네릭
- [ ] String, StringBuilder
- [ ] 불변성

### 3단계: 함수형 (`s03_functional`)

- [ ] 람다, 함수형 인터페이스
- [ ] Stream
- [ ] Optional

### 4단계: 모던 Java (`s04_modern`)

- [ ] record, enum
- [ ] var, switch 식
- [ ] sealed, 텍스트 블록

### 5단계: JVM과 동시성 (`s05_concurrency`)

- [ ] JVM 메모리 구조, GC
- [ ] Thread, synchronized
- [ ] ExecutorService, ConcurrentHashMap

### 6단계: 실무 (별도 Gradle 프로젝트)

- [ ] Gradle, JUnit
- [ ] Spring Boot REST API (DI, JPA, 트랜잭션)

### 코딩테스트 (`algo`, 2단계부터 병행)

- [ ] 해시, 문자열, 정렬
- [ ] 스택/큐, 힙
- [ ] 완전탐색, DFS/BFS
- [ ] 이분탐색, 투포인터
- [ ] DP, 그래프

## 폴더 구조

| 경로 | 내용 |
|---|---|
| `src/study/sNN_주제/` | **공부**. 설명용 예제 코드. 완성된 코드를 읽고 실행해 본다 |
| `src/practice/sNN_주제/` | **실습**. TODO를 직접 채우는 코드 |
| `algo/` | 코딩테스트 풀이. 규칙은 [algo/README.md](algo/README.md) |
| `docs/` | GitHub Pages 사이트. 모르는 것과 공부한 것을 정리한다 |
| `docs/unknown.md` | 모르는 것 목록 |
| `docs/learned/sNN_주제.md` | 공부한 것. 단계별 정리 노트 |
| `docs/interview.md` | 면접 질문 |
| `scripts/compile.sh` | 전체 코드 컴파일 확인 |
| `scripts/run.sh` | 클래스 하나를 컴파일해서 실행 |

`src` 아래 폴더 경로가 곧 패키지 이름이다. 예: `src/practice/s00_oop/Zoo.java`는 `package practice.s00_oop;`

## 실행

IntelliJ에서 이 폴더를 열고 각 파일의 `main`을 실행한다. 터미널에서는:

```bash
./scripts/compile.sh
```

```bash
./scripts/run.sh practice.s00_oop.Zoo
```

```bash
./scripts/run.sh study.s00_oop.EqualsWithoutHashCode
```

## 자동화

- **CI**: push할 때마다 모든 코드가 컴파일되는지 확인한다.
- **Pages**: `docs/`가 바뀌면 사이트를 다시 배포한다. 사이트에는 `docs/` 안의 문서만 올라간다.
