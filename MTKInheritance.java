/* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Matematika;

/* @author RIFQY KURNIAWAN FATTAHILLAH*/
public class MTKInheritance {
    public static void main(String[] args) {
        Matematika2 mtk = new Matematika2();

        int a = 20, b = 7;

        System.out.println("Penjumlahan a+b = " + mtk.tambah(a, b));
        System.out.println("Pengurangan a-b = " + mtk.kurang(a, b));
        System.out.println("Perkalian: " + mtk.kali(a, b));
        System.out.println("Pembagian: " + mtk.bagi(a, b));
        System.out.println("Modulus: " + mtk.modulus(a, b));
    }
}