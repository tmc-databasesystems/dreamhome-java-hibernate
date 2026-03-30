package com.dh.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

//
// Staff class (for Staff table)
//

@Entity
@Table(name = "Staff")
public class Staff {

    @Id
    @Column(name = "staffNo", length = 5, nullable = false)
    private String staffNo;

    @Column(name = "fName", length = 15, nullable = false)
    private String fName;

    @Column(name = "lName", length = 15, nullable = false)
    private String lName;

    @Column(name = "position", length = 10, nullable = false)
    private String position;

    @Column(name = "DOB", nullable = false)
    private LocalDate dob;

    @Column(name = "salary", precision = 8, scale = 2, nullable = false)
    private BigDecimal salary;

    @ManyToOne(optional = false)
    @JoinColumn(name = "branchNo", referencedColumnName = "branchNo")
    private Branch branch;

    // Constructors
    public Staff() {}

    public Staff(String staffNo, String fName, String lName, String position,
                 LocalDate dob, BigDecimal salary, Branch branch) {
        this.staffNo = staffNo;
        this.fName = fName;
        this.lName = lName;
        this.position = position;
        this.dob = dob;
        this.salary = salary;
        this.branch = branch;
    }

    // Getters and Setters
    public String getStaffNo() {
        return staffNo;
    }

    public void setStaffNo(String staffNo) {
        this.staffNo = staffNo;
    }

    public String getFName() {
        return fName;
    }

    public void setFName(String fName) {
        this.fName = fName;
    }

    public String getLName() {
        return lName;
    }

    public void setLName(String lName) {
        this.lName = lName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }
}
