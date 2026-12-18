package controller;

import dto.Person;
import service.PersonService;

import java.util.List;
import java.util.Scanner;

public class PersonController {
    public static void main(String[] args) {

        PersonService personService = new PersonService();
        Scanner sc = new Scanner(System.in);

        System.out.println("=".repeat(20) + " Welcome to jdbc_demo " + "=".repeat(20));

        System.out.println("1: Enter person details");
        System.out.println("2: Update details");
        System.out.println("3: Get persons");
        System.out.println("4: Delete person");
        System.out.println("5: Exit");

        int option = sc.nextInt();

        switch (option) {

            case 1:

                Person person = new Person();

                System.out.println("Enter person ID:");
                person.setId(sc.nextInt());

                System.out.println("Enter person name:");
                person.setName(sc.next());

                System.out.println("Enter person age:");
                person.setAge(sc.nextInt());

                System.out.println("Enter person address:");
                person.setAddress(sc.next());

                System.out.println("Enter person email:");
                person.setEmail(sc.next());

                System.out.println("Enter person phone:");
                person.setPhone(sc.nextLong());

                personService.insertPerson(person);

                System.out.println("Person inserted successfully.");

                break;

            case 2:

                System.out.println("Enter person ID:");
                int id = sc.nextInt();

                System.out.println("Enter person name:");
                String name = sc.next();

                System.out.println("Enter person age:");
                int age = sc.nextInt();

                System.out.println("Enter person address:");
                String address = sc.next();

                System.out.println("Enter person email:");
                String email = sc.next();

                System.out.println("Enter person phone:");
                long phone = sc.nextLong();

                personService.updatePerson(
                        id,
                        name,
                        age,
                        address,
                        email,
                        phone
                );

                System.out.println("Person updated successfully.");

                break;

            case 3:

                List<Person> list = personService.getPersons();

                for (Person p : list) {

                    System.out.println(
                            "Id: " + p.getId() +
                                    " | Name: " + p.getName() +
                                    " | Age: " + p.getAge() +
                                    " | Address: " + p.getAddress() +
                                    " | Email: " + p.getEmail() +
                                    " | Phone: " + p.getPhone()
                    );
                }

                break;

            case 4:

                System.out.println("Enter person ID:");
                int deleteId = sc.nextInt();

                personService.deletePerson(deleteId);

                System.out.println("Person deleted successfully.");

                break;

            case 5:

                System.exit(0);

                break;

            default:

                System.out.println("Invalid option.");


        }

        sc.close();
    }
}
