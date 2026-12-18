package service;

import dao.PersonRepository;
import dto.Person;

import java.util.List;

public class PersonService {
    PersonRepository personRepository = new PersonRepository();

    public void insertPerson(Person person) {
        personRepository.insertPerson(person);
    }

    public void updatePerson(int id, String name, int age,
                             String address, String email, long phone) {

        Person person = personRepository.getById(id);

        if (person == null) {
            throw new RuntimeException("Person not found with id: " + id);
        }

        person.setName(name);
        person.setAge(age);
        person.setAddress(address);
        person.setEmail(email);
        person.setPhone(phone);

        personRepository.updatePerson(person);
    }

    public void deletePerson(int id) {
        personRepository.deletePerson(id);
    }

    public Person getPersonById(int id) {
        return personRepository.getById(id);
    }

    public List<Person> getPersons() {
        return personRepository.getPersons();
    }
}
