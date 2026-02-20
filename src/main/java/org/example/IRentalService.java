package org.example;

public interface IRentalService {

    public void addUser (User user);

    public void addCar(Car car);

    public void rentCar (String email, String plateNumber);

    public void returnCar(String plateNumber);

    public void getAvailableCars ();


    public User findUserByEmail(String email);

}
