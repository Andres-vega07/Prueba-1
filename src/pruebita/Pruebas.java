/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebita;

import javax.swing.*;

/**
 *
 * @author andre
 */
public class Pruebas extends JFrame{
        public Pruebas(){
        setTitle("Hola");
        setBounds(0,0,700,500);
        setLocationRelativeTo(null);
        JButton boton1 = new JButton("Click para explotar");
        add(boton1);
        boton1.addActionListener(e -> {
            JOptionPane.showMessageDialog(null,"jeje bum");
        });
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
}
