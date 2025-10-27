// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    do{
    System.out.println("Wybierz dzialaie: 0-Zakończenie działania 1 - suma, 2 - różnica, 3 - iloczyn, 4 - iloraz, 5 - pole prostokąta, 6 - pole trójkąta(Herona), 7 -a^2+b^2+c^2, 8 - Najmniejsza wartość z 3 liczb");
    System.out.println("Podaj a");
    double a = scanner.nextDouble();
    System.out.println("Podaj b");
    double b = scanner.nextDouble();
    System.out.println("Podaj c");
    double c = scanner.nextDouble();
    System.out.println("Wybierz dzialanie");
    int wybor = scanner.nextInt();
    double wynik = 0;
    boolean poprawnie = true;
    
    if (wybor == 0) {
      System.out.println("Koniec programu.");
      break;
    }
  switch(wybor){
  case 0:  
    System.out.println("Koniec programu.");     
    break;
      
   case 1:
    wynik = a+b;
    break;

  case 2:
    wynik = a-b;
    break;

  case 3:
    wynik = a*b;
    break;
    
  case 4:
    if(b==0){
    System.out.println("Niemożliwe dzielenie przez 0");
    poprawnie=false;
    }
      else{
      wynik = a/b;
      }
    break;

  case 5:
    wynik = a*b;
    break;
    
  case 6:
    double s;
    s = (a+b+c)/2;
    wynik = Math.sqrt(s*(s-a)*(s-b)*(s-c));
    break;

  case 7:
    wynik = a*a+b*b+c*c;
    break;

    case 8:
      if(a<b && a<c){
      wynik = a;
      }
    if(b<a && b<c){
      wynik = b;
    }
    else{
      wynik = c;
    }
    break;
  
  default:
    System.out.println("Blędny wybór");
    poprawnie=false;
}
    
    
  if (poprawnie){
    System.out.println("Wynik: " +wynik);
  }

    }while(true);
    
    }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}