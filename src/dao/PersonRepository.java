package dao;

import connection.PersonConnection;
import dto.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonRepository {
    Connection connection = null;
    PersonConnection personConnection = new PersonConnection();

    public void insertPerson(Person person) {

        connection = personConnection.getConnection();

        String query = "INSERT INTO person (id, name, age, address, email, phone) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, person.getId());
            ps.setString(2, person.getName());
            ps.setInt(3, person.getAge());
            ps.setString(4, person.getAddress());
            ps.setString(5, person.getEmail());
            ps.setLong(6, person.getPhone());
            
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updatePerson(Person person) {

        Connection connection = personConnection.getConnection();

        String query = "UPDATE person SET name = ?, age = ?, address = ?, email = ?, phone = ? WHERE id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, person.getName());
            ps.setInt(2, person.getAge());
            ps.setString(3, person.getAddress());
            ps.setString(4, person.getEmail());
            ps.setLong(5, person.getPhone());
            ps.setInt(6, person.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deletePerson(int id) {

        Connection connection = personConnection.getConnection();

        String query = "DELETE FROM person WHERE id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Person> getPersons() {

        connection = personConnection.getConnection();

        String query = "SELECT * FROM person";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            List<Person> list = new ArrayList<>();

            while (rs.next()) {

                Person person = new Person();

                person.setId(rs.getInt("id"));
                person.setName(rs.getString("name"));
                person.setAge(rs.getInt("age"));
                person.setAddress(rs.getString("address"));
                person.setEmail(rs.getString("email"));
                person.setPhone(rs.getLong("phone"));

                list.add(person);
            }

            return list;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Person getById(int id) {

        connection = personConnection.getConnection();

        String query = "SELECT * FROM person WHERE id = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Person person = new Person();

                person.setId(rs.getInt("id"));
                person.setName(rs.getString("name"));
                person.setAge(rs.getInt("age"));
                person.setAddress(rs.getString("address"));
                person.setEmail(rs.getString("email"));
                person.setPhone(rs.getLong("phone"));

                return person;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }
}
