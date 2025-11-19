package LatihanNakPA_171125;

/**
 * Nama : AL FAYYADH BIN BOMIEDIN
 * Tarikh : 19 Nov 2025
 */
import java.util.Scanner;
public class AnalisisMarkah_3 {
    //Pengisytiharan Umum
    //Array 1 Dimensi
    static String namaPelajar[];
    static double purataPertengahanTahun[];
    static double purataAkhirTahun[];
    static double purataAkhir[];
    static double purataAkhlak[];
    static double purataAqidah[];
    static double purataTajwid[];
    static String matapelajaran[] = {"Akhlak","Aqidah","Tajwid"};
    
    //Array 2 Dimensi
    static double MarkahPertengahanTahun[][];
    static double MarkahAkhirTahun[][];
    
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        int kodMenu=0;
        do{
            MainMenu();
            System.out.print("Masukkan nombor pilihan: ");
            kodMenu = input.nextInt();
            input.nextLine(); //Alter skip bug
            switch(kodMenu){
                case 1:
                    InputNama();
                    break;
            }
        }while(kodMenu!=5);
    }//Tamat main
    public static void MainMenu(){
        System.out.println("SISTEM PENCALONAN PENERIMA ANUGERAH SEKOLAH CENDANA");
        System.out.println("1. DAFTAR MURID");
        System.out.println("2. INPUT MARKAH");
        System.out.println("3. PAPAR MARKAH KESELURUHAN");
        System.out.println("4. PAPAR ANALISIS MARKAH");
        System.out.println("5. KELUAR");
        System.out.println("Pilih satu menu.");
    }//Tamat MainMenu
    public static void InputNama(){
        System.out.print("Sila masukkan bilangan pelajar: ");
        int bilPelajar = input.nextInt();
        input.nextLine(); //Alter skip bug
        
        namaPelajar = new String[bilPelajar];
        purataPertengahanTahun = new double[bilPelajar];
        purataAkhirTahun = new double[bilPelajar];
        purataAkhir = new double[bilPelajar];
        purataAkhlak = new double[bilPelajar];
        purataAqidah = new double[bilPelajar];
        purataTajwid = new double[bilPelajar];
        
        int i;
        for(i=0;i<namaPelajar.length;i++){
            System.out.print("Sila masukkan nama pelajar "+(i+1)+" : ");
            namaPelajar[i] = input.nextLine();
        }
        System.out.println("Daftar Murid Selesai");
    }
}//Tamat class
