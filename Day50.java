import java.util.Scanner;

public class Day50java {
    public static void main(String[] args) {
       
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan angka\t:");
        int angka = n.nextInt();
        
        String hasil = angka %2==0 ? "genap" : "ganjil";
        System.out.println("angka tersebut adalah "+ hasil);
    }
    
}
