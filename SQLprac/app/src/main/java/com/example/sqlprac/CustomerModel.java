package com.example.sqlprac;

public class CustomerModel {
    private int id;
    private String name;
    private int age;
    private boolean isSingle;

    public CustomerModel(int id, String name, int age, boolean isSingle) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.isSingle = isSingle;
    }

    public CustomerModel() {
    }

    @Override
    public String toString() {
        return "CustomerModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", isSingle=" + isSingle +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isSingle() {
        return isSingle;
    }

    public void setSingle(boolean single) {
        isSingle = single;
    }
}
