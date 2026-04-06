public class Abstraction01 {
    public static void main(String[] args) {
        FuelCar fcar=new FuelCar();
        fcar.Start();
        fcar.Acceleration();
        fcar.Break();
        fcar.Stop();

        System.out.println();
        ElectricCar ecar=new ElectricCar();
        ecar.Start();
        ecar.Acceleration();
        ecar.Break();
        ecar.Stop();
    }

}
abstract class Car{
    void Start(){
        System.out.println("Car is starting");
    }
    abstract void Acceleration();
        

    abstract void Break();

    void Stop(){
        System.out.println("car is stopped");
    }
}
class FuelCar extends Car{
    void Acceleration(){
        System.out.println("Fuel Car is Accelerating");
    }

    void Break(){
        System.out.println("break applied on Fuel car");
    }
}
class ElectricCar extends Car{
    void Acceleration(){
        System.out.println("Electric Car is Accelerating");
    }

    void Break(){
        System.out.println("break applied on Electri Car");
    }
}