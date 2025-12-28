package VehicleRentalSystem1;

//normally when booking a vehicle customer should know about the vehicle no,rent,type,days

public class Customer extends BaseFunctionality implements CustomerInterface{
    private String vehicleType;
    private int rentDays;


    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getRentDays() {
        return rentDays;
    }

    public void setRentDays(int rentDays) {
        this.rentDays = rentDays;
    }
}