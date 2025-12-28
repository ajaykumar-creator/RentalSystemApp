package VehicleRentalSystem1;
public interface VehicleInterface extends BaseFunctionalityInterface {
    public void book(int days);
    public void cancel();
    public void book(int days,int hours);

}