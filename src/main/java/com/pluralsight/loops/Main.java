package com.pluralsight.loops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Person> people = new ArrayList<>();

        people.add(new Person("John", "Smith", 25));
        people.add(new Person("Sarah", "Johnson", 32));
        people.add(new Person("Michael", "Brown", 45));
        people.add(new Person("Emily", "Davis", 19));
        people.add(new Person("James", "Wilson", 52));
        people.add(new Person("Ashley", "Moore", 28));
        people.add(new Person("David", "Taylor", 37));
        people.add(new Person("Jessica", "Anderson", 24));
        people.add(new Person("Christopher", "Thomas", 61));
        people.add(new Person("Amanda", "Jackson", 22));

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine();

        List<Person> matches = new ArrayList<>();

        for (Person person : people) {
            if (person.getFirstName().equalsIgnoreCase(searchName)
                    || person.getLastName().equalsIgnoreCase(searchName)) {
                matches.add(person);
            }
        }

        System.out.println("\nMatching People:");

        if (matches.isEmpty()) {
            System.out.println("No matches found.");
        } else {
            for (Person person : matches) {
                System.out.println(person);
            }
        }


        int totalAge = 0;
        int oldestAge = people.get(0).getAge();
        int youngestAge = people.get(0).getAge();

        for (Person person : people) {
            totalAge += person.getAge();

            if (person.getAge() > oldestAge) {
                oldestAge = person.getAge();
            }

            if (person.getAge() < youngestAge) {
                youngestAge = person.getAge();
            }
        }

        double averageAge = (double) totalAge / people.size();

        System.out.printf("%nAverage Age: %.2f%n", averageAge);
        System.out.println("Oldest Age: " + oldestAge);
        System.out.println("Youngest Age: " + youngestAge);

    }
}