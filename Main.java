package org.example;


import java.sql.Date;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {


        // List of owners with no cars

        Stream<Owner> ownerStream1 = CarRepository.owners.stream();

        List<Owner> ownerList = ownerStream1.filter(ow -> ow.cars == null).toList();

        System.out.println(ownerList);


        // create a map of name of person and number of cars he/she owns

        Map<String,Integer> map = new HashMap<>();

        List<Owner> ownersWithCars = CarRepository.owners
                .stream()
                .filter(ow -> ow.getCars() != null && !ow.getCars().isEmpty())
                .toList();
        List<String> ownerNames = new ArrayList<>();
        ownersWithCars.stream().forEach(ow->ownerNames.add(ow.getName()));
        System.out.println(ownerNames);

        List<Integer> carNumbers = new ArrayList<>();
        ownersWithCars.stream().forEach(ow->carNumbers.add(ow.cars.size()));

        for(int i=0;i<ownerNames.size();i++){
            map.put(ownerNames.get(i),carNumbers.get(i));
        }



        //List cars not owned by any one

        List<String> ownedCarNumbers = new ArrayList<>();

        ownersWithCars.stream().forEach(ow-> ownedCarNumbers.add(String.valueOf(ow.cars.get(4))));

        System.out.println(ownedCarNumbers);



        //Exception Handling

        CustomHashMap cmap = new CustomHashMap();
        cmap.put("Ayush","male");
        cmap.put("Ayush","male");



    }
}