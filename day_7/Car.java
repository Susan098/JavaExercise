public class CarModel {

    String model;
    int year;
  

   CarModel( String model, int year){

    
     this.model = model;
     this.year = year;

   }


    void displayInfo(){
     System.out.println("Car Model: " + model);
     System.out.println(" Year: " + year);
    }

    public static void main(String[] args) {
        CarModel car = new CarModel("BMW m5", 2025);
        car.displayInfo();
    }

    
    
        

   
}

