public class ParkingTester {

    public static void main(String[] args)
    {
        ParkingLot lot = new ParkingLot();
        System.out.println(lot);

        Car ford = new Car("Ford", "Blue", true);
        lot.park(ford);
        System.out.println(lot);

        Car mazda = new Car("Mazda", "Black", false);
        lot.park(mazda);
        System.out.println(lot);

        lot.remove(0);   // remove the first car
        System.out.println(lot);
    }

}
