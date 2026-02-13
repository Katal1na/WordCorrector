
package app;

public class Main {

    public static void main(String[] args) {
        DataProvider provider = new DataProvider();
        Corrector corrector = new Corrector();

        getOutput(corrector.handleData(provider.getData()));
    }

    private static void getOutput(String output) {
        System.out.println(output);
    }
}
