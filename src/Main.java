import java.util.Locale;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
////
////    double a = scanner.nextDouble(); // 4
////    double b = scanner.nextDouble(); // 0
////
////    if(b!=0) {
////      System.out.println(a/b);
////    }
////    else {
////      System.out.println("eded 0 oldugu ucun bolune bilmez");
////    }
////
//
//
//
//  String name  = scanner.nextLine();
////  String surname  = scanner.nextLine();
//    System.out.println(name.length());

    // toUpperCase -> butun herfleri boyudur
    // toLowerCase -> butun herfleri kicildir
    // length() -> daxil olunan textin uzunlugunu qaytarir
//
//    int sum = 0;
//    int cutSum = 0;
//    int tekSum = 0;
//
//    for(int i = 1; i<=10;i++){
//      if(i%2==0) {
//        System.out.println("cut: " + i);
//        cutSum +=i;
//      } else {
//        System.out.println( "tek: " +i);
//        tekSum +=i;
//      }
//      sum+=i;
//
//    }
//    System.out.println("butun ededlerin cemi: " + sum);
//    if(tekSum > cutSum)     System.out.println("tek ededlerin cemi: " + tekSum);
//    else System.out.println("cut ededlerin cemi: " + cutSum);

//    int num = 121;
//    int yuzluk = num/100;
//    int onluq = (num/10)%10;
//    int teklik = num%10;
//    121
//    123
//    5255
    // 5525
    // 5525




//
//
//    System.out.print("Enter number: ");
//    int input = scanner.nextInt();
//    int num = input;
//    int reverse = 0;
//    // TODO: while
//    while(input>0){
//      reverse*=10;
//      reverse+=input%10;
//      input/=10;
//    }
//    //TODO: for
//    for(int i = input;i>0;i/=10){
//      reverse*=10;
//      reverse+=i%10;
//    }
//
//    if(reverse == num) System.out.println(num + " ededi polindrom ededdir tersden oxunanda: " + reverse);
//    else System.out.println(num + " ededi polindrom eded deyil tersden oxunanda: " + reverse);


    int num1 = scanner.nextInt();
    int num2 = scanner.nextInt();
    int num3 = scanner.nextInt();

    if(num1>num2 && num1>num3) System.out.println(num1);
    else if(num2>num1 && num2>num3)System.out.println(num2);
    else System.out.println(num3);



//    int teklik2 = 0;
//    while(num2>0){
//      teklik2 =  num2%=10;
//      System.out.println(teklik2);
//      num2 /= 10;
//    }
//    System.out.println(teklik2);
//    for(int i = num2;i>0;i%=10){
//      System.out.println(i);
//      i/=10;
//    }
//    System.out.println("yuzluk: " +yuzluk);
//    System.out.println("onluq: " + onluq);
//    System.out.println("teklik: " + teklik);
//    if(teklik == yuzluk) System.out.println("bu eded polindrom ededdir.");

  }
}


/*
  ISTIFADECI 2 AD DAXIL EDIR HEMEN ADLAR BOYUDULMUS SEKILDE CHAPA CIXIR
  TASK 2 ADLARIN UZUNLUGU TOPLANIR
  TASK3 ADLARIN UZUNLUQLARI AYRI AYRILIQDA CHAPA VERILIR
 */


/**
 * ISTIFADECI AD DAXIL ETSIN
 * DAXIL OLUNAN ADIN UZUNLUGU 2 DEN KICIK VE YA BERABERDIRSE
 * BU AD KECERLI DEYIL TEXTINI GERI QAYTARAQ
 */



