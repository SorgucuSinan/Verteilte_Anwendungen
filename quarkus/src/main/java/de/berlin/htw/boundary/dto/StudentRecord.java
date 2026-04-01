package de.berlin.htw.boundary.dto;

public class StudentRecord {
    public long id;
    public String matrikelnummer;
    public String name;

    public StudentRecord() {
    }

    public StudentRecord(long id, String matrikelnummer, String name) {
        this.id = id;
        this.matrikelnummer = matrikelnummer;
        this.name = name;
    }
}
