package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)  {

    RentalServiceImpl userService = new RentalServiceImpl();
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        userService.addUser(new User(2, "Junior", "Junior@gmail.com"));
        userService.addUser(new User(5, "Layenx", "Layenx@gmail.com"));
        userService.addUser(new User(4, "Jeff", "Jeff@gmail.com"));
        userService.addUser(new User(2, "Taj", "Taj@gmail.com"));

        userService.addCar(new Car("BLT60F", "Ford", 2021, true));
        userService.addCar(new Car("BLT60F", "Hyundai", 2023, false));

        userService.rentCar("layenx@gmail.com", "BLT60F");

        System.out.println(userService);




    }
}
