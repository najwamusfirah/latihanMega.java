//membuat aturcara latihanMega
import java.util.Scanner;
public class latihanMega{
	public static void main (String args[]){
	Scanner input=new Scanner(System.in);
	
	String namaPekerja;
	int bilhari;
	int bilgaji;
	
	
	System.out.print("Masukkan nama pekerja: ");
	namaPekerja = input.nextLine();
	
	System.out.print("Masukkan bilangan hari bekerja sebulan (1-31): ");
	bilhari = input.nextInt();
	
	
	while (bilhari > 31){
		System.out.println(" ");
		System.out.println(" ");
		System.out.println("Ralat bilangan hari mestilah tidak melebihi 31 hari");
		System.out.println(" ");
		System.out.println(" ");
		System.out.print("Sila masukkan semula bilangan hari bekerja: ");
		bilhari = input.nextInt();
		System.out.println(" ");
		System.out.print("Sistem memaparkan rumusan gaji bulanan bagi pengguna: ");
	}

		bilgaji = bilhari * 180;
	
	
		System.out.println(" ");
		System.out.println("=====================================================");
		System.out.println(" ");
		System.out.println("SLIP GAJI MEGA INDUSTRIES SDN.BHD");
		System.out.println("================================================");
		System.out.println("Nama Pekerja : " + namaPekerja );
		System.out.println("Bilangan hari bekerja : " + bilhari );
		System.out.println("Kadar Gaji Sehari :   RM180.00");
		System.out.println("Gaji bulanan : RM" + bilgaji);
		
		System.out.println("================================================");

}
}