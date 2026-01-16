import java.util.Scanner;

class Main {
  private static final Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    menu();

    String borrowerName = input("Borrower name");
    double propertyValue = Double.parseDouble(input("Property value"));
    double loanAmount = Double.parseDouble(input("Loan amount (in USD)"));
    int loanTerm = Integer.parseInt(input("Loan Term (in years)"));
    double annualInterestRate = Double.parseDouble(input("Annual interest rate (in decimal)"));

    Mortgage mortgage = new Mortgage(propertyValue, loanAmount, annualInterestRate, loanTerm, borrowerName);
    mortgage.displayLoanInfo();

    sc.close();
  }

  private static void menu() {
    System.out.println("-------------------------");
    System.out.println("Bienvenido a banco patito");
    System.out.println("Proceso de creación de credito hipotecario");
    System.out.println("Ingresa los datos solicidatos");
    System.out.println("-------------------------");
  }

  private static String input(String prompt) {
    String result = "";
    try {
      System.out.print(prompt + ": ");
      result = sc.next();
    } catch (Exception e) {
      System.out.println(e);
    }
    return result;
  }
}
