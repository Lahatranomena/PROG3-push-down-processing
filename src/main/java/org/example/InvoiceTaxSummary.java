package org.example;

import java.util.Objects;

public class InvoiceTaxSummary {
    private double ht;
    private double tva;
    private double ttc;

    public InvoiceTaxSummary(double ht, double tva, double ttc) {
        this.ht = ht;
        this.tva = tva;
        this.ttc = ttc;
    }

    public InvoiceTaxSummary() {}

    public double getHt() {
        return ht;
    }

    public void setHt(double ht) {
        this.ht = ht;
    }

    public double getTva() {
        return tva;
    }

    public void setTva(double tva) {
        this.tva = tva;
    }

    public double getTtc() {
        return ttc;
    }

    public void setTtc(double ttc) {
        this.ttc = ttc;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InvoiceTaxSummary that)) return false;
        return Double.compare(ht, that.ht) == 0 && Double.compare(tva, that.tva) == 0 && Double.compare(ttc, that.ttc) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ht, tva, ttc);
    }

    @Override
    public String toString() {
        return "InvoiceTaxSummary{" +
                "ht=" + ht +
                ", tva=" + tva +
                ", ttc=" + ttc +
                '}';
    }
}
