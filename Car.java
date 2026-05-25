package vechicle;

abstract class Car implements Vehicle, MusicSystem
{
    String brand;

    Car(String brand)
    {
        this.brand = brand;
    }

    void displayBrand()
    {
        System.out.println("Car Brand: " + brand);
    }

    abstract void fuelType();
}
