interface Vehicle{
    void start();
}

class Car implements Vehicle{
    public void start(){
        System.out.println("Start the car");
    }
}

public class Problem01_VehicleExample {
    public static void main(String[] args){
        Car c = new Car();
        c.start();
    }
}
