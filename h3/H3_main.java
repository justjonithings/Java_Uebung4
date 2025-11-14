package h3;

public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat = 14.2f;
        float fahrenheitFloat = 0.0f;
        double celsiusDouble = 14.2;
        double fahrenheitDouble= 0.0;

        fahrenheitFloat = celsiusFloat * (9f/5f) + 32;

        fahrenheitDouble = celsiusDouble * (9./5.) + 32;

    }
}
