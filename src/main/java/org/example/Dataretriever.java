package org.example;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Dataretriever {

    DBConnection connection =  new DBConnection();

    List<InvoiceTotal> findInvoiceTotals() {
        List<InvoiceTotal> invoiceTotals = new ArrayList<>();

        try (Connection conn = connection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("""
                select invoice.id, invoice.customer_name, invoice.status, sum(invoice_line.quantity*invoice_line.unit_price) as total
                from invoice join invoice_line on invoice.id = invoice_line.invoice_id
                group by invoice.id, invoice.customer_name order by invoice.id;
                """);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                InvoiceTotal invoiceTotal = new InvoiceTotal();
                invoiceTotal.setId(rs.getInt("id"));
                invoiceTotal.setCustomerName(rs.getString("customer_name"));
                invoiceTotal.setStatus(StatusEnum.valueOf(rs.getString("status")));
                invoiceTotal.setAmout(rs.getDouble("total"));

                invoiceTotals.add(invoiceTotal);
            }
            connection.closeConnection(conn);
            return invoiceTotals;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    List<InvoiceTotal> findConfirmedAndPaidInvoiceTotals() {
        List<InvoiceTotal> invoiceTotals = new ArrayList<>();

        try (Connection conn = connection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("""
                select invoice.id, invoice.customer_name, invoice.status, sum(invoice_line.quantity*invoice_line.unit_price) as total
                from invoice join invoice_line on invoice.id = invoice_line.invoice_id
                where status = 'CONFIRMED' or status = 'PAID'
                group by invoice.id, invoice.customer_name, invoice.status order by invoice.id;
                """);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                InvoiceTotal invoiceTotal = new InvoiceTotal();
                invoiceTotal.setId(rs.getInt("id"));
                invoiceTotal.setCustomerName(rs.getString("customer_name"));
                invoiceTotal.setStatus(StatusEnum.valueOf(rs.getString("status")));
                invoiceTotal.setAmout(rs.getDouble("total"));

                invoiceTotals.add(invoiceTotal);
            }
            return invoiceTotals;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    InvoiceStatusTotals computeStatusTotals() {
        try( Connection conn = connection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("""
                 SELECT
                     SUM(CASE WHEN invoice.status = 'PAID'
                              THEN invoice_line.unit_price * invoice_line.quantity ELSE 0 END) AS total_paid,
                 
                     SUM(CASE WHEN invoice.status = 'CONFIRMED'
                              THEN invoice_line.unit_price * invoice_line.quantity ELSE 0 END) AS total_confirmed,
                 
                     SUM(CASE WHEN invoice.status = 'DRAFT'
                              THEN invoice_line.unit_price * invoice_line.quantity ELSE 0 END) AS total_draft
                 
                 FROM invoice_line
                 JOIN invoice ON invoice_line.invoice_id = invoice.id;
                 
                 """);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                InvoiceStatusTotals invoiceStatusTotal = new InvoiceStatusTotals();
                invoiceStatusTotal.setTotalPaid(rs.getDouble("total_paid"));
                invoiceStatusTotal.setTotalConfirmed(rs.getDouble("total_confirmed"));
                invoiceStatusTotal.setTotalDraft(rs.getDouble("total_draft"));

                return invoiceStatusTotal;
            }
            throw new RuntimeException("Status not found");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    Double computeWeightedTurnover() {

        try( Connection conn = connection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("""
                 SELECT
                     SUM(
                         CASE
                             WHEN invoice.status = 'PAID'
                                 THEN invoice_line.quantity * invoice_line.unit_price * 1.0
                             WHEN invoice.status = 'CONFIRMED'
                                 THEN invoice_line.quantity * invoice_line.unit_price * 0.5
                             WHEN invoice.status = 'DRAFT'
                                 THEN invoice_line.quantity * invoice_line.unit_price * 0.0
                             ELSE 0
                             END
                     ) AS total
                 FROM invoice
                          JOIN invoice_line ON invoice.id = invoice_line.invoice_id;
                 """);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Double total = 0.0;
                total = rs.getDouble("total");
                return total;
            }
            throw new RuntimeException("Status not found");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    List<InvoiceTaxSummary> findInvoiceTaxSummaries() {
        List<InvoiceTaxSummary> invoiceTaxSummaries = new ArrayList<>();

        try (Connection conn = connection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("""
                SELECT
                    invoice.id,
                    SUM(invoice_line.quantity * invoice_line.unit_price) AS total_ht,
                    SUM(invoice_line.quantity * invoice_line.unit_price * 0.2) AS total_tva,
                    SUM(invoice_line.quantity * invoice_line.unit_price * 1.2) AS total_ttc
                FROM invoice_line
                JOIN invoice ON invoice.id = invoice_line.invoice_id
                GROUP BY invoice.id
                ORDER BY invoice.id;
                """);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                InvoiceTaxSummary invoiceTaxSummary = new InvoiceTaxSummary();
                invoiceTaxSummary.setHt(rs.getDouble("total_ht"));
                invoiceTaxSummary.setTva(rs.getDouble("total_tva"));
                invoiceTaxSummary.setTtc(rs.getDouble("total_ttc"));

                invoiceTaxSummaries.add(invoiceTaxSummary);
            }
            return invoiceTaxSummaries;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    BigDecimal computeWeightedTurnoverTtc() {

        try( Connection conn = connection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement("""
                 SELECT
                     SUM(
                         CASE
                             WHEN invoice.status = 'PAID'
                                 THEN (invoice_line.quantity * invoice_line.unit_price * 1.2)*1
                             when invoice.status = 'CONFIRMED'
                                 then (invoice_line.quantity * invoice_line.unit_price * 1.2)*0.5
                             when invoice.status = 'DRAFT'
                                 then (invoice_line.quantity * invoice_line.unit_price * 1.2)*0
                         else 0
                     END
                     ) AS total_ttc
                 FROM invoice_line
                          JOIN invoice ON invoice.id = invoice_line.invoice_id;
                 """);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                BigDecimal total;
                total = rs.getBigDecimal("total_ttc");
                return total;
            }
            throw new RuntimeException("Status not found");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
