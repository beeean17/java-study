# 0단계: 객체지향 기초

[처음으로](../index.md)

- 실습 코드: [src/practice/s00_oop](https://github.com/beeean17/java-study/tree/main/src/practice/s00_oop)
- 예제 코드: [src/study/s00_oop](https://github.com/beeean17/java-study/tree/main/src/study/s00_oop)

## 추상 클래스, 인터페이스, 다형성

실습: `Zoo.java`

- **추상 클래스** (`abstract class Animal`): 직접 객체를 만들 수 없다. 공통 상태(`name`)와 공통 동작(`introduce()`)은 부모가 갖고, 동물마다 다른 `sound()`만 자식이 구현한다.
- **인터페이스** (`Swimmable`): "무엇을 할 수 있는가"를 나타낸다. `Dog`만 구현했다. 클래스는 하나만 상속할 수 있지만 인터페이스는 여러 개 구현할 수 있다.
- **다형성**: `List<Animal>`에 `Dog`와 `Cat`을 함께 담고 `a.introduce()`를 부르면, 변수 타입이 아니라 실제 객체의 `sound()`가 실행된다.
- `a instanceof Swimmable s`: 타입 확인과 형변환을 한 번에 한다.

## static / final

실습: `Zoo.java`

- **static 필드** (`count`): 객체가 아니라 클래스에 하나만 있다. 모든 `Animal` 객체가 같은 값을 공유하므로 생성자에서 증가시키면 전체 개수가 된다. `Animal.getCount()`처럼 클래스 이름으로 접근한다.
- **final 필드** (`name`): 생성자에서 한 번 넣으면 다시 바꿀 수 없다.

## List, Set

실습: `SetBasic.java`

- **List**: 순서가 있고 중복을 허용한다. `List.of(...)`로 만든 리스트는 수정할 수 없다.
- **Set**: 중복을 허용하지 않는다. `HashSet`은 넣은 순서를 보장하지 않는다.
- 방문자 5명을 `HashSet`에 담으면 서로 다른 3명만 남는다. `contains`로 있는지 바로 확인할 수 있다.

## equals / hashCode

실습: `SetTest.java`, 예제: `EqualsWithoutHashCode.java`

- `HashSet`은 `hashCode()`로 넣을 칸을 고르고, 그 칸 안에서만 `equals()`로 같은지 비교한다.
- 그래서 `equals`만 재정의하면 값이 같은 두 객체가 서로 다른 칸에 들어가 중복으로 저장된다.
- 규칙: **equals가 같다고 하는 두 객체는 hashCode도 같아야 한다.** `Objects.hash(x, y)`처럼 equals에서 비교하는 필드로 만든다.

| | `SetTest`의 `Point` (둘 다 재정의) | 예제의 `BrokenPoint` (equals만) |
|---|---|---|
| 같은 좌표 두 번 `add` 후 `size()` | 1 | 2 |
| `contains(new ...(1, 2))` | true | false |
