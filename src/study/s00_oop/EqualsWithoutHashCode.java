package study.s00_oop;

import java.util.HashSet;
import java.util.Set;

// 예제: equals만 재정의하고 hashCode를 빼먹으면 HashSet에서 무슨 일이 생기는가
// 실습 practice/s00_oop/SetTest.java 의 Point와 비교해서 읽는다.

class BrokenPoint {
    private final int x;
    private final int y;

    BrokenPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // equals는 "좌표가 같으면 같은 점"이라고 답한다.
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BrokenPoint p)) return false;
        return x == p.x && y == p.y;
    }

    // hashCode를 재정의하지 않았다.
    // Object의 기본 hashCode는 객체마다 다른 값을 주므로, 좌표가 같아도 해시값이 다르다.
    // (컴파일러도 -Xlint 옵션에서 이 실수를 경고한다.)
}

public class EqualsWithoutHashCode {
    public static void main(String[] args) {
        BrokenPoint a = new BrokenPoint(1, 2);
        BrokenPoint b = new BrokenPoint(1, 2);

        // equals로 직접 비교하면 같다고 나온다.
        System.out.println(a.equals(b));            // true

        // HashSet은 hashCode로 먼저 칸(버킷)을 고르고, 그 칸 안에서만 equals로 비교한다.
        // a와 b는 해시값이 달라 서로 다른 칸에 들어가므로 equals가 호출될 기회조차 없다.
        Set<BrokenPoint> points = new HashSet<>();
        points.add(a);
        points.add(b);
        System.out.println(points.size());          // 2 (중복이 걸러지지 않음)
        System.out.println(points.contains(new BrokenPoint(1, 2)));  // false
    }
}
