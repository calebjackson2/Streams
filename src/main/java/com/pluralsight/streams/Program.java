package com.pluralsight.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Person> people = new ArrayList<>();
        people.add(new Person("Liam", "Anderson", 25));
        people.add(new Person("Emma", "Johnson", 30));
        people.add(new Person("Noah", "Williams", 22));
        people.add(new Person("Olivia", "Brown", 29));
        people.add(new Person("Ava", "Jones", 27));
        people.add(new Person("Elijah", "Garcia", 33));
        people.add(new Person("Sophia", "Miller", 24));
        people.add(new Person("Lucas", "Davis", 35));
        people.add(new Person("Isabella", "Rodriguez", 21));
        people.add(new Person("Mason", "Martinez", 40));

        System.out.print("Enter a first or last name to search: ");
        String searchName = scanner.nextLine().trim();

        List<Person> matches = new ArrayList<>();
        for (Person person : people) {
            if (person.getFirstName().equalsIgnoreCase(searchName) ||
                    person.getLastName().equalsIgnoreCase(searchName)) {
                matches.add(person);
            }
        }

        if (matches.isEmpty()) {
            System.out.println("No people found with the name: " + searchName);
        } else {
            System.out.println("Matches found:");
            for (Person p : matches) {
                System.out.println(" - " + p);
            }
        }
        int totalAge = 0;
        int oldest = Integer.MIN_VALUE;
        int youngest = Integer.MAX_VALUE;

        for (Person p : people) {
            int age = p.getAge();
            totalAge += age;
            if (age > oldest) oldest = age;
            if (age < youngest) youngest = age;
        }
        double averageAge = (double) totalAge / people.size();
        System.out.printf("%nAverage age: %.2f%n", averageAge);
        System.out.println("Oldest person age: " + oldest);
        System.out.println("Youngest person age: " + youngest);

        scanner.close();
    }
}