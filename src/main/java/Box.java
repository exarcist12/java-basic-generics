import java.util.ArrayList;
import java.util.List;

public class Box<T extends Fruit> {
    private List<T> listFruits;

    public Box(){
        this.listFruits = new ArrayList<>();
    }

    public List<T> getListFruits(){
        return listFruits;
    }

    public void putFruitInToBox(List<? extends T> newListFruits){
        for(T t : newListFruits){
            listFruits.add(t);
        }
    }

    public int weight(){
        int weight = 0;
        for (T t: listFruits){
            weight+=t.getWeight();
        }
        return weight;
    }

    public boolean compare(Box<? extends Fruit> anotherBox){
         if ((this.weight() == (anotherBox.weight()))) {
             return true;
         } else
             return false;
    }

    public static void moveAll(Box<? super Fruit> dest, Box<? extends Fruit> src){
            dest.putFruitInToBox(src.getListFruits());
            src.getListFruits().removeAll(src.getListFruits());

    }
}
