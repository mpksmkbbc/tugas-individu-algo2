/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.mini.project;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Caca Core
 */
public class MiniProject {

    public static void main(String[] args) {
        // Polymorphism menggunakan tipe Interface Borrowable
        List<Borrowable> items = new ArrayList<>();
        
        items.add(new DigitalBook("Kata", "Rintik Sedu", "978-979-780-932-4", 2.5f));
        items.add(new PrintedBook("Geez & Ann 1", "Rintik Sedu", " 978-979-780-958-4", 2017, 1.0f));
        items.add(new DigitalBook("Mariposa", "Luluk HF", "978-602-5508-615", 3.0f));

        System.out.println("==== DAFTAR PEMINJAMAN ====");
        
        // Polymorphism borrow()
        for (Borrowable item : items) {
            item.borrow();
        }

        System.out.println("\n==== TAMPILKAN DETAIL ====");
        
        // Polymorphism display()
        for (Borrowable item : items) {
            // Casting aman karena kita tahu semua item adalah Book
            ((Book) item).display(); 
            System.out.println("--------------------------------");
        }
        
        System.out.println("\n==== DEMO PENGEMBALIAN ====");
         for (Borrowable item : items) {
            item.returnItem();
        }
    }
}
