import java.util.Scanner;

public class bantuanpemerintah {
 public static void main(String[] args) {
     Scanner in=new Scanner(System.in);
     System.out.println("Input gaji: (<2juta)");
     int gaji  =in.nextInt();
     System.out.println("input jarak rumah");
    int jarak = in.nextInt();

    System.out.println("gaji:"+gaji);
    System.out.println("jarak:");
    if(jarak >10 && gaji< 2000000 ){
        System.out.println("menerima bantuan");
    }else {
        System.out.println("tidak menerima bantuan");
    }
    in.close();
 }

}
