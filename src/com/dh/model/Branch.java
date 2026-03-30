package com.dh.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

//
// Branch class (for Branch table)
//

@Entity
@Table(name = "Branch")
public class Branch {

    @Id
    @Column(name = "branchNo", length = 4, nullable = false)
    private String branchNo;

    @Column(name = "street", length = 25, nullable = false)
    private String street;

    @Column(name = "city", length = 15, nullable = false)
    private String city;

    @Column(name = "postcode", length = 8, nullable = false)
    private String postcode;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<Staff> staff = new ArrayList<>();

    // Constructors
    public Branch() {}

    public Branch(String branchNo, String street, String city, String postcode) {
        this.branchNo = branchNo;
        this.street = street;
        this.city = city;
        this.postcode = postcode;
    }

    // Getters and Setters
    public String getBranchNo() {
        return branchNo;
    }

    public void setBranchNo(String branchNo) {
        this.branchNo = branchNo;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostcode() {
        return postcode;
    }

    public void setPostcode(String postcode) {
        this.postcode = postcode;
    }

    public List<Staff> getStaff() {
        return staff;
    }

    public void setStaff(List<Staff> staff) {
        this.staff = staff;
    }

    public void addStaff(Staff s) {
        staff.add(s);
        s.setBranch(this);
    }

    public void removeStaff(Staff s) {
        staff.remove(s);
        s.setBranch(null);
    }
}

