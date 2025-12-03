package com.example.contacts.model;

public class Contact {
    private int id;
    private int userId;
    private String firstName;
    private String lastName;
    private String phone;

    public Contact() {}


    public Contact(int userId, String first, String last, String phone) {
        this.userId = userId;
        this.firstName = first;
        this.lastName = last;
        this.phone = phone;
    }


    public Contact(int id, int userId, String firstName, String lastName, String phone) {
        this.id = id;
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
