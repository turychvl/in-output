import java.util.ArrayList;
import java.util.Scanner;
public class Car {

    private String brand;
    private int year;
        Car(String brand, int year){
            this.brand = brand;
            this.year = year;
        }
    @Override
    public String toString(){
        return "Car{brand='"+brand+"', year="+year+"}";
    }
  public static void main(String[] args) {
        ArrayList<Car> cars = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Car's name:");
        String brand = input.nextLine();
        System.out.println("Enter Car's year:");
        int year = input.nextInt();
      //System.out.println(brand +" "+year);

      cars.add(new Car(brand, year));
        for (Car car : cars){
            System.out.println(car.toString());
        }


    }

}