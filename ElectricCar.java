package vechicle;

class ElectricCar extends Car
{
    ElectricCar(String brand)
    {
        super(brand);
    }

    public void start()
    {
        System.out.println("Electric Car Started");
    }

    public void stop()
    {
        System.out.println("Electric Car Stopped");
    }

    public void playMusic()
    {
        System.out.println("Playing Music");
    }

    void fuelType()
    {
        System.out.println("Fuel Type: Battery");
    }
}