package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RentalServiceImpl implements IRentalService{

    List<User> usersList = new ArrayList<>();
    List<Car> carsList = new ArrayList<>();
    Map<Integer, User> userById = new HashMap<>();
    Map<String, Car> plateId = new HashMap<>();


    @Override
    public void addUser(User user) {

        if (userById.containsKey(user.getId())) {
            System.out.println("This ID is already exist" + user.getId());
        } else  {
            usersList.add(user);
            userById.put(user.getId(), user);
            System.out.println("The user has been added");

        }

    }

    @Override
    public void addCar(Car car) {
            if (plateId.containsKey(car.getPlateNumber())){
                System.out.println("This plate is already exist");
            }

            else {
                carsList.add(car);
                plateId.put(car.getPlateNumber(), car);
                System.out.println("The Car is added");
            }
    }

    @Override
    public void rentCar(String email, String plateNumber) {

        if (userById.isEmpty()){
            System.out.println("The User is not exist!");
        } else if(plateId.isEmpty()){
            System.out.println("The Car does not exist");
        } else if (plateId.get(plateId).isAvailable() == false)
        {
            System.out.println("The Car is not available");
        }
        else {
            System.out.println("false");
        }


    }

    @Override
    public void returnCar(String plateNumber) {

    }

    @Override
    public void getAvailableCars() {

    }

    @Override
    public User findUserByEmail(String email) {
        return null;
    }
}
