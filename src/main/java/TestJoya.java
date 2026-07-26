package com.bellezatotal;

import com.bellezatotal.dao.JoyaDAO;
import com.bellezatotal.modelo.Joya;

public class TestJoya {
    public static void main(String[] args) {
        JoyaDAO dao = new JoyaDAO();
        
        // 1. INSERTAR - CREATE
        System.out.println("--- INSERTANDO ---");
        Joya j1 = new Joya(0, "Anillo Plata", "Anillo artesanal", 450000, "anillo.jpg");
        if(dao.insertar(j1)){
            System.out.println("Joya insertada OK");
        }else{
            System.out.println("Error al insertar");
        }
        
        // 2. LISTAR - READ
        System.out.println("\n--- LISTANDO JOYAS ---");
        dao.listar().forEach(j -> 
            System.out.println(j.getIdJoya() + " | " + j.getNombre() + " | $" + j.getPrecio())
        );
    }
}