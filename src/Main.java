//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int clientBalance = 100;
        int addingFunds = 1500;
        int bonusRub;
        int clientNewBalance = clientBalance + addingFunds;
        int keyToWord;
        String finishText;

        if ( addingFunds - 1000 >= 100 ){
            bonusRub = addingFunds  / 100;
            clientNewBalance += bonusRub;
        }
        keyToWord = clientNewBalance % 10;
        if ( keyToWord == 0 || keyToWord >= 5 && keyToWord <= 9 ) {
            finishText = " рублей.";
        } else if ( keyToWord >= 2 && keyToWord <= 4 ) {
            finishText = " рубля.";
        } else {
            finishText = " рубль.";
        }

        System.out.println( clientNewBalance % 10 );

        System.out.println( "На вашем балансе " + clientNewBalance + finishText );

    }
}