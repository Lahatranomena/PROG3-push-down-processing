package org.example;

import java.util.Objects;

public class InvoiceTotal {
    private int id;
    private String customerName;
    private StatusEnum status;
    private double total;

    public InvoiceTotal(int id, String customerName, StatusEnum status) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.total = 0;
    }

    public InvoiceTotal(int id, String customerName, double total) {
        this.id = id;
        this.customerName = customerName;
        this.total = total;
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

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InvoiceTotal that)) return false;
        return id == that.id && Double.compare(total, that.total) == 0 && Objects.equals(customerName, that.customerName) && status == that.status;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerName, status, total);
    }

    @Override
    public String toString() {
        return "InvoiceTotal{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", status=" + status +
                ", total=" + total +
                '}';
    }
}
