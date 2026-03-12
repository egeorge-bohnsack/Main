public class AnimalFarm {
public static final String pig = "length: 10";
public static final String dog = "length: " + pig.length();

    public static void main(String[] args) {
        System.out.println(pig);
        System.out.println(dog);
        System.out.println("Animals are equal: " + (pig == dog));
    }

}
