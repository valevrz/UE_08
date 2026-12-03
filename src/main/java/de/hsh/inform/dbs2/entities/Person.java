package de.hsh.inform.dbs2.entities;

import jakarta.persistence.*;

@Entity()
@Table(name = "UE08_MOVIE")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer personId;

    private String name;

    private Person(int personId, String name) {
        this.personId = personId;
        this.name = name;
    }

    public Person() {

    }

    public String getName() { return name; }

    public Integer getPersonId() { return personId; }
}
