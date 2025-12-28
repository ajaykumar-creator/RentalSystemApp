package VehicleRentalSystem1;

public class Car extends Vehicle implements CarInterface {

    public void driverIncluded(){
        System.out.println("Driver included");
    }

    @Override
    public void cancel(){
        System.out.println("Can't Cancel your booking");
    }




}