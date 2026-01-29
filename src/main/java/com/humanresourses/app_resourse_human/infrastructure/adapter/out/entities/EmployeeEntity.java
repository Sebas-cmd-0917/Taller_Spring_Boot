package com.humanresourses.app_resourse_human.infrastructure.adapter.out.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class EmployeeEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "personId", nullable = false, length = 20)
    private String personId;

    @Column(name = "date_birth")
    private LocalDate dateBirth;

    @Column(name = "epslId")
    private Integer epsId;

    @Column(name = "arlId")
    private Integer arlId;

    @Column(name = "pensionfunId")
    private Integer pensionFundId;

    @Column(name = "typeEmployeeId")
    private Integer typeEmployeeId;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getPersonId() { return personId; }
    public void setPersonId(String personId) { this.personId = personId; }

    public LocalDate getDateBirth() { return dateBirth; }
    public void setDateBirth(LocalDate dateBirth) { this.dateBirth = dateBirth; }

    public Integer getEpsId() { return epsId; }
    public void setEpsId(Integer epsId) { this.epsId = epsId;}

    public Integer getArlId() { return arlId; }
    public void setArlId(Integer arlId) {this.arlId = arlId; }

    public Integer getPensionFundId() { return pensionFundId; }
    public void setPensionFundId(Integer pensionFundId) { this.pensionFundId = pensionFundId; }

    public Integer getTypeEmployeeId() { return typeEmployeeId; }

    public void setTypeEmployeeId(Integer typeEmployeeId) { this.typeEmployeeId = typeEmployeeId; }


}
