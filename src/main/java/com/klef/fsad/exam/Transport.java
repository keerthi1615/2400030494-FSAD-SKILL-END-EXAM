package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name = "transport")
public class Transport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String date;
    private String status;

    public Transport() {}

    public Transport(String name, String date, String status) {
        this.name = name;
        this.date = date;
        this.status = status;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + date + " " + status;
    }
}