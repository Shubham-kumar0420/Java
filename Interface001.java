public class Interface001 {
    public static void main(String[] args) {
        FuelCar fcar=new FuelCar();
        fcar.Start();
        fcar.Accelerate();
        fcar.Break();
        System.out.println();

        ElectricCar Ecar=new ElectricCar();
        Ecar.Start();
        Ecar.Accelerate();
        Ecar.Break();
    }
}
//interface-->instead of class we write interface.
//it only tells about what not about how 
//how is being told by the child class which will inheri. 

//multiple inheritance ispossible through (interface)
interface Car{
    void Start();

    void Accelerate();

    void Break();
}
class FuelCar implements Car{
    public void Start(){
        System.out.println("Fuel Car has started");
    }
    public void Accelerate(){
        System.out.println("Fuel Car is Accelerating");
    }
    public void Break(){
        System.out.println("Fuel Car is stopping");
    }
}

class ElectricCar implements Car{
    public void Start(){
        System.out.println("Fuel Car has ElectricCar");
    }
    public void Accelerate(){
        System.out.println("Electric Car is Accelerating");
    }
    public void Break(){
        System.out.println("Electric Car is stopping");
    }
}