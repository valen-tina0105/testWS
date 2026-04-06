/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unipiloto.ws.testws.entidad;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlRootElement(name = "persona")
@XmlType(propOrder = {"id", "fullName", "age", "salary"})
public class Person {

    private int id;
    private String fullName;
    private int age;
    private double salary;

    private static final double SALARIO_MINIMO = 1300000;

    public Person() {}

    public Person(int id, String fullName, int age) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.salary = calcularSalario();
    }

    private double calcularSalario() {
        return (age * SALARIO_MINIMO) / 3;
    }

    @XmlElement
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @XmlElement
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @XmlElement
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
        this.salary = calcularSalario();
    }

    @XmlElement
    public double getSalary() {
        return salary;
    }
}