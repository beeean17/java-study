package practice.s00_oop;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Point {
    private final int x;
    private final int y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Point p)) return false;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
public class SetTest {
    public static void main(String[] args) {
        Set<String> names = new HashSet<>();
        names.add("nero");
        names.add("nero");
        System.out.println(names.size());                       // (1)

        Set<Point> points = new HashSet<>();
        points.add(new Point(1, 2));
        points.add(new Point(1, 2));
        System.out.println(points.size());                      // (2)
        System.out.println(points.contains(new Point(1, 2)));   // (3)
    }
}
