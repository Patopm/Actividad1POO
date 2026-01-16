/**
 * Mortgage class that handles creation and caclculation for monthly payments
 */
public class Mortgage {
  /** Value in USD of the property */
  private double propertyValue;
  /** Amount of credit acepted by the issuer bank */
  private double loanAmount;
  /** Interest rate being charge at annual rate */
  private double annualInterestRate;
  /** Period of years the loan should be paid */
  private int loanTerm;
  /** Name of the client that requests the mortgage */
  private String borrowerName;

  /**
   * Constructor for the {@link Mortgage} class
   * 
   * @param propertyValue
   * @param loanAmount
   * @param annualInterestRate
   * @param loanTerm
   * @param borrowerName
   */
  public Mortgage(double propertyValue, double loanAmount, double annualInterestRate, int loanTerm,
      String borrowerName) {
    this.propertyValue = propertyValue;
    this.loanAmount = loanAmount;
    this.annualInterestRate = annualInterestRate;
    this.loanTerm = loanTerm;
    this.borrowerName = borrowerName;
  }

  /**
   * Calculates monthly payment for the Mortgage based on the annual interest rate
   * and loan term
   */
  public double calculateMonthlyPayment() {
    double monthlyRate = annualInterestRate / 12 / 100;
    int numberOfPayments = loanTerm * 12;

    if (monthlyRate == 0) {
      return loanAmount / numberOfPayments;
    }

    return loanAmount * (monthlyRate * Math.pow(1 + monthlyRate, numberOfPayments)) /
        (Math.pow(1 + monthlyRate, numberOfPayments) - 1);
  }

  public void displayLoanInfo() {
    System.out.println("--------------------");
    System.out.println("Borrower: " + borrowerName);
    System.out.println("Property value: $" + propertyValue);
    System.out.println("Loan amount: $" + loanAmount);
    System.out.println("Annual interest rate: " + annualInterestRate + "%");
    System.out.println("Loan term: " + loanTerm + " years");
    System.out.printf("Estimated monthly payment: $%.2f%n", calculateMonthlyPayment());
    System.out.println("--------------------");
  }

  public double getPropertyValue() {
    return propertyValue;
  }

  public void setPropertyValue(double propertyValue) {
    this.propertyValue = propertyValue;
  }

  public double getLoanAmount() {
    return loanAmount;
  }

  public void setLoanAmount(double loanAmount) {
    this.loanAmount = loanAmount;
  }

  public double getAnnualInteresRate() {
    return annualInterestRate;
  }

  public void setAnnualInteresRate(double annualInterestRate) {
    this.annualInterestRate = annualInterestRate;
  }

  public double getLoanTerm() {
    return loanTerm;
  }

  public void setLoanTerm(int loanTerm) {
    this.loanTerm = loanTerm;
  }

  public String getBorrowerName() {
    return borrowerName;
  }

  public void setBorrowerName(String borrowerName) {
    this.borrowerName = borrowerName;
  }
}
