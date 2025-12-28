package VehicleRentalSystem1;

//to clear the redundancy vehicle is created to car and bike similar variables


public abstract class Vehicle extends BaseFunctionality implements VehicleInterface{

    public void book(int days) {
        System.out.println("Booking Successful");
        System.out.println("rent days");
        System.out.println(days);
        System.out.println("the rent is");
        int store = this.getRent() * days;
        System.out.println(store);
    }

        public void book(int days,int hours){
            int stores=hours/24;
            System.out.println("Booking Successful");
            System.out.println("rent days");
            System.out.println(days);
            System.out.println("the rent is");
            int stor =this.getRent()*(days+stores);
            System.out.println(stor);




        }





    public void cancel(){
        System.out.println("your booking is cancelled");
    }


}