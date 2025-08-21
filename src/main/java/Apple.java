public class Apple extends Fruit{

    private int weight;

    public Apple(int weight) {
        super(weight);
        this.weight = weight;
    }

    @Override
    public int getWeight() {
        return weight;
    }

    @Override
    public void setWeight(int weight) {
        this.weight = weight;
    }
}
