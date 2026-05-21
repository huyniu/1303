package bai1303;

import java.util.ArrayList;

public class InvoiceManager implements Manage<Invoice> {
    private ArrayList<Invoice> invoiceList = new ArrayList<>();

    @Override
    public void add(Invoice item) {
        invoiceList.add(item);
        System.out.println("Hóa đơn đã được thêm thành công.");
    }

    @Override
    public void update(int index, Invoice item) {
        if (index >= 0 && index < invoiceList.size()) {
            invoiceList.set(index, item);
            System.out.println("Hóa đơn đã được sửa thành công.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < invoiceList.size()) {
            invoiceList.remove(index);
            System.out.println("Hóa đơn đã được xóa thành công.");
        }
    }

    @Override
    public void display() {
        for (int i = 0; i < invoiceList.size(); i++) {
            System.out.println((i + 1) + ". " + invoiceList.get(i).toString());
        }
    }

    public int findIndexById(int id) {
        for (int i = 0; i < invoiceList.size(); i++) {
            if (invoiceList.get(i).getId() == id) {
                return i; // Trả về index trong ArrayList
            }
        }
        return -1;
    }
}