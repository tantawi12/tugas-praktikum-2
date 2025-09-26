/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas2;

/**
 *
 * @author Azra Shifa Fajri
 */
public class Bingo {
    
    String[] lirik = {"B", "I", "N", "G", "O"};

    public Bingo() {
        nyanyi();
    }

    public void nyanyi() {
        for (int i = 0; i < lirik.length; i++) {
            System.out.println("There was a farmer who had a dog,");
            System.out.println("And Bingo was his name-o.");

            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < lirik.length; k++) {
                    if (k <= i) {
                        System.out.print("(clap)");
                    } else {
                        System.out.print(lirik[k]);
                    }
                    if (k < lirik.length - 1) System.out.print("-");
                }
                System.out.println();
            }

            System.out.println("And Bingo was his name-o.\n");
        }
    }
}
