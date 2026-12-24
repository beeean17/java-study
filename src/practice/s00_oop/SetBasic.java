package practice.s00_oop;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetBasic {
    public static void main(String[] args) {
        List<String> visitors = List.of("nero", "blakey", "nero", "choco", "blakey");

        // TODO 1: Set을 만들고 반복문으로 visitors를 모두 담기
        // TODO 2: 서로 다른 방문자가 몇 명인지 출력
        // TODO 3: "choco"가 방문했는지 출력 (true/false)

        Set<String> set = new HashSet<>();
        for(String a : visitors) set.add(a);
        System.out.println(set.size());
        System.out.println(set.contains("choco"));
    }
}
