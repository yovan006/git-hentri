package com.example.buspass.domain;

import jakarta.persistence.*;
import java.sql.Date;

@Entity
public class BusPass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int passId;

    private String route;
    private Date validFrom;
    private Date validTo;
    private String status;

    private int studentId;

    public BusPass(){}

    public int getPassId() { return passId; }
    public void setPassId(int passId) { this.passId = passId; }

    public String getRoute() { return route; }
    public void setRoute(String route) { this.route = route; }

    public Date getValidFrom() { return validFrom; }
    public void setValidFrom(Date validFrom) { this.validFrom = validFrom; }

    public Date getValidTo() { return validTo; }
    public void setValidTo(Date validTo) { this.validTo = validTo; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
}
