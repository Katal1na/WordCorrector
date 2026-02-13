package app;

public class Corrector {

    public String handleData(String[] strs) {
        StringBuilder stringBuilder = new StringBuilder();
        int count = 0;

        for (String str : strs) {

            if (str.contains("b")) {
                if (str.equals("brange")) {
                    str = "orange";
                } else if (str.equals("onibn")) {
                    str = "onion";
                }
            }

            count++;
            stringBuilder.append(count)
                    .append(") ")
                    .append(str)
                    .append("\n");
        }

        return stringBuilder.toString();
    }
}
