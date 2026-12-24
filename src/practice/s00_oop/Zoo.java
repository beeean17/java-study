package practice.s00_oop;

import java.util.ArrayList;
import java.util.List;

interface Swimmable {
    void swim();
}

abstract class Animal {
    private final String name;
    // TODO 1: 지금까지 만들어진 동물 수를 세는 필드 count
    private static int count = 0;

    Animal(String name) {
        this.name = name;
        // TODO 1: count 증가
        count++;
    }

    abstract void sound();

    void introduce() {
        System.out.print(name + ": ");
        sound();
    }

    static int getCount(){return count;}
}

// TODO 2: Animal을 상속한 Dog("멍멍"), Cat("야옹")
class Dog extends Animal implements Swimmable{
    Dog(String name) {
        super(name);
    }
    @Override
    void sound() {
        System.out.println("멍멍");
    }
    @Override
    public void swim(){
        System.out.println("첨벙첨벙");
    }
}
class Cat extends Animal {
    Cat(String name) {
        super(name);
    }
    @Override
    void sound() {
        System.out.println("야옹");
    }

}

public class Zoo {
    public static void main(String[] args) {
        // TODO 3: List<Animal>에 Dog와 Cat을 담고 반복문으로 introduce() 호출
        // TODO 4: 동물이 총 몇 마리인지 출력
        Cat nero = new Cat("nero");
        Dog blakey = new Dog("blakey");
        List<Animal> animals = new ArrayList<>();
        animals.add(nero);
        animals.add(blakey);

        for(Animal a : animals){
            a.introduce();
            if(a instanceof Swimmable s){
                s.swim();
            }
        }
        System.out.println(Animal.getCount());
    }
}
