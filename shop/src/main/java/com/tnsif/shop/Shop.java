package com.tnsif.shop;

import jakarta.persistence.*;

@Entity
@Table(name = "shop", schema = "shopmodule")
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shop_id")
    private Integer shopId;

    @Column(name = "shop_category", length = 100)
    private String shopCategory;

    @Column(name = "shop_employee_id")
    private Integer shopEmployeeID;

    @Column(name = "shop_name", length = 100)
    private String shopName;

    @Column(name = "customers")
    private Integer customers;

    @Column(name = "shop_status", length = 50)
    private String shopStatus;

    @Column(name = "shop_owner", length = 100)
    private String shopOwner;

    @Column(name = "lease_status", length = 50)
    private String leaseStatus;

    // Default constructor
    public Shop() {
    }

    // Parameterized constructor
    public Shop(Integer shopId, String shopCategory, Integer shopEmployeeID, String shopName,
                Integer customers, String shopStatus, String shopOwner, String leaseStatus) {
        this.shopId = shopId;
        this.shopCategory = shopCategory;
        this.shopEmployeeID = shopEmployeeID;
        this.shopName = shopName;
        this.customers = customers;
        this.shopStatus = shopStatus;
        this.shopOwner = shopOwner;
        this.leaseStatus = leaseStatus;
    }

    // Getters and Setters
    public Integer getShopId() {
        return shopId;
    }

    public void setShopId(Integer shopId) {
        this.shopId = shopId;
    }

    public String getShopCategory() {
        return shopCategory;
    }

    public void setShopCategory(String shopCategory) {
        this.shopCategory = shopCategory;
    }

    public Integer getShopEmployeeID() {
        return shopEmployeeID;
    }

    public void setShopEmployeeID(Integer shopEmployeeID) {
        this.shopEmployeeID = shopEmployeeID;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public Integer getCustomers() {
        return customers;
    }

    public void setCustomers(Integer customers) {
        this.customers = customers;
    }

    public String getShopStatus() {
        return shopStatus;
    }

    public void setShopStatus(String shopStatus) {
        this.shopStatus = shopStatus;
    }

    public String getShopOwner() {
        return shopOwner;
    }

    public void setShopOwner(String shopOwner) {
        this.shopOwner = shopOwner;
    }

    public String getLeaseStatus() {
        return leaseStatus;
    }

    public void setLeaseStatus(String leaseStatus) {
        this.leaseStatus = leaseStatus;
    }

    @Override
    public String toString() {
        return "Shop [shopId=" + shopId + ", shopCategory=" + shopCategory + ", shopEmployeeID=" + shopEmployeeID
                + ", shopName=" + shopName + ", customers=" + customers + ", shopStatus=" + shopStatus
                + ", shopOwner=" + shopOwner + ", leaseStatus=" + leaseStatus + "]";
    }
}
