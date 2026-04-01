public class MainTask2 {
    public static void main(String[] args) {

        Car car = new Car("Civic", "Honda", 2020, 20000, "Black", 10);

        System.out.println(car);

        car.sell(2);

        System.out.println("Model: " + car.getModel());
        System.out.println("Quantity: " + car.getQuantity());

        car.setPrice(18000);
        car.setColor("Red");

        System.out.println("After changes:");
        System.out.println(car);
    }
}