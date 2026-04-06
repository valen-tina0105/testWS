/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unipiloto.ws.testws.entidad;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("service")
public class Service {

    private static Map<Integer, Person> persons = new HashMap<>();

    static {
        for (int i = 0; i < 10; i++) {
            Person person = new Person();
            int id = i + 1;
            person.setId(id);
            person.setFullName("My wonderful Person " + id);
            person.setAge(new Random().nextInt(40) + 1);
            persons.put(id, person);
        }
        Person valentina = new Person();
        valentina.setId(11);
        valentina.setFullName("Valentina");
        valentina.setAge(19);
        persons.put(valentina.getId(), valentina);
    }

    @GET
    @Path("/getPersonByIdXML/{id}")
    @Produces(MediaType.APPLICATION_XML)
    public Person getPersonByIdXML(@PathParam("id") int id) {
        return persons.get(id);
    }

    @GET
    @Path("/getPersonByIdJson/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Person getPersonByIdJson(@PathParam("id") int id) {
        return persons.get(id);
    }

    @GET
    @Path("/getAllPersonsInXML")
    @Produces(MediaType.APPLICATION_XML)
    public List<Person> getAllPersonsInXML() {
        return new ArrayList<>(persons.values());
    }

    @GET
    @Path("/getAllPersonsInJson")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Person> getAllPersonsInJson() {
        return new ArrayList<>(persons.values());
    }

    @POST
    @Path("/addPersonInJson")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Person addPersonInJson(Person person) {
        person.setAge(person.getAge());
        persons.put(person.getId(), person);
        return person;
    }

    @GET
    @Path("/getAverageSalaryJSON")
    @Produces(MediaType.APPLICATION_JSON)
    public String getAverageSalaryJSON() {
        double suma = 0;
        for (Person p : persons.values()) {
            suma += p.getSalary();
        }
        double promedio = 0;
        if (!persons.isEmpty()) {
            promedio = suma / persons.size();
        }
        return "{\"average\":" + promedio + "}";
    }

    @GET
    @Path("/getSumSalaryJSON")
    @Produces(MediaType.APPLICATION_JSON)
    public String getSumSalaryJSON() {
        double suma = 0;
        for (Person p : persons.values()) {
            suma += p.getSalary();
        }
        return "{\"sum\":" + suma + "}";
    }
}
