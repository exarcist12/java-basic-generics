import java.util.List;

public class Main {

    public static void main(String[] args) {
        Apple apple = new Apple(5);
        Apple apple2 = new Apple(6);
        Apple apple3 = new Apple(3);
        Orange orange = new Orange(4);
        Orange orange2 = new Orange(7);
        Orange orange3 = new Orange(6);
        Box<Apple> boxApple = new Box<>();
        boxApple.putFruitInToBox(List.of(apple, apple2));
        Box<Orange> boxOrange = new Box<>();
        boxOrange.putFruitInToBox(List.of(orange, orange2));
        Box<Fruit> boxFruit = new Box<>();
        boxFruit.putFruitInToBox(List.of(apple3, orange3));
        System.out.println(boxApple.weight());
        System.out.println(boxOrange.weight());
        System.out.println(boxFruit.weight());
        System.out.println(boxApple.compare(boxOrange));
        System.out.println(boxOrange.compare(boxFruit));
        Box.moveAll(boxFruit, boxApple);
        boxApple.getListFruits();
        boxFruit.getListFruits();
        System.out.println(boxApple.weight());
        System.out.println(boxFruit.weight());
    }
}
