package vechicle;

public class Main
{
    public static void main(String[] args)
    {
        ElectricCar car = new ElectricCar("Tesla");

        car.displayBrand();
        car.start();
        car.playMusic();
        car.fuelType();
        car.stop();
    }
}
