package org.example;

import java.util.Objects;

public class InvoiceStatusTotals {
    private double totalPaid;
    private double totalConfirmed;
    private double totalDraft;

    public InvoiceStatusTotals(double totalPaid, double totalConfirmed, double totalDraft) {
        this.totalPaid = totalPaid;
        this.totalConfirmed = totalConfirmed;
        this.totalDraft = totalDraft;
    }

    public InvoiceStatusTotals() {}

    public double getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(double totalPaid) {
        this.totalPaid = totalPaid;
    }

    public double getTotalConfirmed() {
        return totalConfirmed;
    }

    public void setTotalConfirmed(double totalConfirmed) {
        this.totalConfirmed = totalConfirmed;
    }

    public double getTotalDraft() {
        return totalDraft;
    }

    public void setTotalDraft(double totalDraft) {
        this.totalDraft = totalDraft;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof InvoiceStatusTotals that)) return false;
        return Double.compare(totalPaid, that.totalPaid) == 0 && Double.compare(totalConfirmed, that.totalConfirmed) == 0 && Double.compare(totalDraft, that.totalDraft) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalPaid, totalConfirmed, totalDraft);
    }

    @Override
    public String toString() {
        return "InvoiceStatusTotals{" +
                "totalPaid=" + totalPaid +
                ", totalConfirmed=" + totalConfirmed +
                ", totalDraft=" + totalDraft +
                '}';
    }
}
