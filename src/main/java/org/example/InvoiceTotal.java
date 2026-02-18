package org.example;

import java.util.Objects;

public class InvoiceTotal {
    private int id;
    private String customerName;
    private StatusEnum status;
    private double amout;

    public InvoiceTotal(int id, String customerName, StatusEnum status) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.amout = 0;
    }

    public InvoiceTotal(int id, String customerName, double total) {
        this.id = id;
        this.customerName = customerName;
        this.amout = total;
    }

    public InvoiceTotal() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public StatusEnum getStatus() {
        return status;
    }

    public void setStatus(StatusEnum status) {
        this.status = status;
    }

    public double getAmout() {
        return amout;
    }

    public void setAmout(double amout) {
        this.amout = amout;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InvoiceTotal that)) return false;
        return id == that.id && Double.compare(amout, that.amout) == 0 && Objects.equals(customerName, that.customerName) && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerName, status, amout);
    }

    @Override
    public String toString() {
        return "InvoiceTotal{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", status=" + status +
                ", total=" + amout +
                '}';
    }
}
