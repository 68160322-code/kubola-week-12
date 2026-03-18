public class TestBottle {
    public static void main(String[] args) {
        Bottle b7 = new Bottle(7,0);
        Bottle b10 = new Bottle(10,0);

        System.out.println("Start");
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nStep 1: Fill 7-litre bottle");
        b7.filled();
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nStep 2: Pour all water from 7L bottle to 10L bottle");
        b7.pourAll(b10);
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nStep 3: Fill 7-litre bottle again");
        b7.filled();
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nStep 4: Pour water from 7L to 10L until 10L is full");
        b7.pourUntilFull(b10);
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nStep 5: Empty 10-litre bottle");
        b10.pourAll();
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nStep 6: Pour remaining water from 7L to 10L");
        b7.pourAll(b10);
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nStep 7: Fill 7-litre bottle again");
        b7.filled();
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nStep 8: Pour water from 7L to 10L until 10L is full");
        b7.pourUntilFull(b10);
        b7.showInfo();
        b10.showInfo();

        System.out.println("\nResult: We get 6 litres in the 7-litre bottle.");
    }
}