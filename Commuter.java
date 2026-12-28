import java.util.Objects;

// Represents a passenger using a transport card
public class Commuter {
    private int commuterId;
    private String fullName;
    private double cardBalance;
    private boolean hasStudentPass;

    public Commuter(int commuterId, String fullName, double cardBalance, boolean hasStudentPass) {
        this.commuterId = commuterId;
        this.fullName = fullName;
        this.setCardBalance(cardBalance);
        this.hasStudentPass = hasStudentPass;
    }

    public int getCommuterId() {
        return commuterId;
    }

    public void setCommuterId(int commuterId) {
        this.commuterId = commuterId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public double getCardBalance() {
        return cardBalance;
    }

    public void setCardBalance(double cardBalance) {
        if (cardBalance >= 0) {
            this.cardBalance = cardBalance;
        }
    }

    public boolean isHasStudentPass() {
        return hasStudentPass;
    }

    public void setHasStudentPass(boolean hasStudentPass) {
        this.hasStudentPass = hasStudentPass;
    }

    public void topUpCard(double amount) {
        if (amount > 0) {
            cardBalance += amount;
            System.out.println(fullName + " topped up $" + amount + ". New balance: $" + String.format("%.2f", cardBalance));
        }
    }

    public boolean payFare(double standardPrice) {
        // Students pay 50% of the standard fare
        double finalFare = hasStudentPass ? standardPrice * 0.5 : standardPrice;
        if (cardBalance >= finalFare) {
            cardBalance -= finalFare;
            System.out.println(fullName + " paid $" + String.format("%.2f", finalFare) +
                    ". Remaining balance: $" + String.format("%.2f", cardBalance));
            return true;
        }
        System.out.println(fullName + " does not have enough balance ($" + String.format("%.2f", finalFare) + " needed).");
        return false;
    }

    @Override
    public String toString() {
        return "Commuter | ID: " + commuterId +
                " | Name: " + fullName +
                " | Balance: $" + String.format("%.2f", cardBalance) +
                " | Student Pass: " + (hasStudentPass ? "Yes" : "No");
    }

    // Two commuters are equal if they share the same ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Commuter commuter = (Commuter) o;
        return commuterId == commuter.commuterId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(commuterId);
    }
}
