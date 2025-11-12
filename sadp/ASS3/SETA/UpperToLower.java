// import java.util.Scanner;

// public class UpperToLower{
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter text: ");
//         String input = sc.nextLine();

//         // Convert to lowercase
//         String lower = input.toLowerCase();

//         System.out.println("Converted text: " + lower);

//         sc.close();
//     }
// }


// Component Interface
interface Text {
    String getText();
}

// Concrete Component
class PlainText implements Text {
    private String text;
    public PlainText(String text) {
        this.text = text;
    }
    public String getText() {
        return text;
    }
}

// Decorator
class LowerCaseDecorator implements Text {
    private Text innerText;
    public LowerCaseDecorator(Text innerText) {
        this.innerText = innerText;
    }
    public String getText() {
        return innerText.getText().toLowerCase();
    }
}

public class UpperToLower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = sc.nextLine();

        Text text = new PlainText(input);
        Text lowerText = new LowerCaseDecorator(text);

        System.out.println("Converted text: " + lowerText.getText());
        sc.close();
    }
}
