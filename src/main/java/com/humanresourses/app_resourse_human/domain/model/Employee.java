package com.humanresourses.app_resourse_human.domain.model;

import java.time.LocalDate;

public class Employee {

    private Integer id;
    private String personId;
    private LocalDate dateBirth;
    private Integer epsId;
    private Integer pensionFoundId;
    private Integer typeEmployeeId;

    public Employee() {}

    public Employee(Integer id, String personId, LocalDate dateBirth, Integer epsId, Integer pensionFoundId,
            Integer typeEmployeeId) {
        this.id = id;
        this.personId = personId;
        this.dateBirth = dateBirth;
        this.epsId = epsId;
        this.pensionFoundId = pensionFoundId;
        this.typeEmployeeId = typeEmployeeId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPersonId() {
        return personId;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public LocalDate getDateBirth() {
        return dateBirth;
    }

    public void setDateBirth(LocalDate dateBirth) {
        this.dateBirth = dateBirth;
    }

    public Integer getEpsId() {
        return epsId;
    }

    public void setEpsId(Integer epsId) {
        this.epsId = epsId;
    }

    public Integer getPensionFoundId() {
        return pensionFoundId;
    }

    public void setPensionFoundId(Integer pensionFoundId) {
        this.pensionFoundId = pensionFoundId;
    }

    public Integer getTypeEmployeeId() {
        return typeEmployeeId;
    }

    public void setTypeEmployeeId(Integer typeEmployeeId) {
        this.typeEmployeeId = typeEmployeeId;
    }

    




    
    
}
