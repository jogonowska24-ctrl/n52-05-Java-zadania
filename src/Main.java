//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
  // to see how IntelliJ IDEA suggests fixing it.
  IO.println(String.format("Hello and welcome!"));

  for (int i = 1; i <= 5; i++) {
    //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
    // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
    IO.println("i = " + i);
  }
}

String imie = "Jowita";
String nazwisko = "Ogonowska";

if((args.length == 2) && (args[0].equals(imie)) && (args[1].equals(nazwisko)))
        {
        System.out.println("Przy tym komputerze siedzi wlasciciel");

        else if(args.length == 2)
        {
        System.out.println("Przy tym komputerze siedzi " + args[0] + " " + args[1]);
}
}
        else
        {
        System.out.println("Proszę podać dokładnie 2 parametry");
}
String wynik = "";

for (int i = 0; i < args.length; i++) {
wynik += args[i] + ", ";
        }

        System.out.println(wynik);
Scanner wejscie = new Scanner (System.in);
System.out.println("Proszę podać liczbę wierszy");

int iWiersze = wejscie.nextInt();
System.out.println("\nProszę podać liczbę kolumn");

int iKolumny = wejscie.nextInt();

System.out.println("\n======================================\n");
for (int j=1; j <= iWiersze; j++)
        {
        for(int i =1; i<= iKolumny; i++)
        {
        System.out.print(i*j + "\t");
    }
            System.out.println();
}
String[] imiona = {"Piotr", "Anna", "Jan", "Leszek"};
for (int i = 0; i < imiona.length; i++)
        {
        System.out.println(i + 1 + ". " + imiona[i]);
}
        System.out.println("Podaj liczbę 1:");
int liczba1 = Integer.parseInt(new Scanner(System.in).nextLine());

System.out.println("Podaj liczbe 2:");
int liczba2 = Integer.parseInt(new Scanner(System.in).nextLine());
private static void wyliczSredniaProceduralnie(double liczba1, double liczba2)
{
  double srednia = (liczba1 + liczba2) / 2;
  System.out.printf("Średnia to: %1$s \r\n", srednia);
}
private static double wyliczSredniaFunkcyjnie(double liczba1, double liczba2)
{
  double srednia = (liczba1 + liczba2) / 2;

  return srednia;
}
wyliczSredniaProceduralnie(liczba1, liczba2);

double wynik = wyliczSredniaFunkcyjnie(liczba1, liczba2);
System.out.printf("Średnia to: %1$s \r\n", wynik);