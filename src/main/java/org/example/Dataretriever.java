package org.example;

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
            connection.closeConnection(conn);
            return invoiceTotals;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
