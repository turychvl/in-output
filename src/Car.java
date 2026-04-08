 import java.util.Scanner;
import java.util.ArrayList;
public class Car {
    private String brand;
    private int year;
    Car(String brand, int year){
        if(brand=="" || brand==" "){
            this.brand = "no name";
        }
        if (year == 0 || year<1900){
            this.year = 2026;
        }
        this.brand = brand;
        this.year = year;

    }
    public void setBrand(String brand){
        this.brand = brand;
    }
    public void setYear(int year){
        this.year = year;
    }
    @Override
    public String toString(){
        return "Car."+brand+" : "+year;
    }

    public static void main(String[] args) {
        System.out.println("Welcome, enter ur car's brand and year to star using this consl app!");
        ArrayList<Car> carArray = new ArrayList<>();  // так динамічний масив створили
        Scanner input = new Scanner(System.in); // екземляр класа сканнер є
        System.out.println("Enter ur Car's name");
        String brand = input.nextLine();
        System.out.println("Enter ur Car's year");
        int year = input.nextInt();
        input.nextLine(); // очищення буфера
        carArray.add(new Car(brand,year)); //  збереження в динамічний масив обєкта класу Car
        int checkNum; // вибір меню
        int carIndex; // вибір по машини по індексу
        Car tempCar; // тимчасовий обєкт для update або delete
         String yAnswer;
        while (true){
            System.out.println("Press 1 to add car, press 2 to update car, press 3 to remove car, press 4 to show car's database, press 5 to exit");
            checkNum = input.nextInt();
            input.nextLine();
            if (checkNum==1){
                System.out.println("Welcome to add session. Please add ur car's name ");
                brand = input.nextLine();
                System.out.println("Please add ur car's year");
                year = input.nextInt();
                input.nextLine();
                carArray.add(new Car(brand,year));
            }
            if (checkNum==2){

                System.out.println("Welcome to update session. Please type index of ur car. U have "+carArray.size()+" cars. Please start with 0");
                carIndex = input.nextInt();
                input.nextLine();  // очищення буфера
                tempCar = carArray.get(carIndex);
                System.out.println(tempCar.toString());
                // Update за доп. setter
                System.out.println("Update Car's name");
                tempCar.setBrand(input.nextLine());
                System.out.println("Update Car's year");
                tempCar.setYear(input.nextInt());
                input.nextLine();  // очищення буфера
                System.out.println("Success!!");
                tempCar.toString();
            }
            if (checkNum==3){
                System.out.println("Welcome to remove session. Please type index of ur car. U have "+carArray.size()+" cars. Please start with 0");
                carIndex = input.nextInt();
                input.nextLine();  // очищення буфера
                tempCar = carArray.get(carIndex);
                System.out.println(tempCar.toString());
                System.out.println("Press yes to delete or no to get to the main menu");
                if(carIndex>carArray.size()){
                    System.out.println("U can not delete Cars if the index is bigger than there is in  storage!");
                }else{
                    yAnswer = input.nextLine();
                    if (yAnswer.equals("yes")){
                        carArray.remove(carIndex);
                        System.out.println("Success!!");
                    }
                }

            }
            if (checkNum==4){
                if(carArray.size()==0){
                    System.out.println("No Cars in storage");
                }
                for(Car car : carArray){
                    System.out.println(car);
                }
            }
            if (checkNum==5){
                System.out.println("Run the program again");
                break;
            }

        }
    }

}