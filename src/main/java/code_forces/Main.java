package code_forces;

import java.io.FileInputStream;

public class Main {
    public static void main(String[] args) throws Exception {
        FileInputStream fis = new FileInputStream("./test_case.txt");
        String input = new String(fis.readAllBytes());
        fis.close();
        fis = new FileInputStream("./test_case_answer.txt");
        String expectedOutput = new String(fis.readAllBytes());

        int questionNumber = 1;

        String result = switch (questionNumber) {
            case 1 -> code_forces.question1.Main.test(input);
            case 2 -> code_forces.question2.Main.test(input);
            case 3 -> code_forces.question3.Main.test(input);
            case 4 -> code_forces.question4.Main.test(input);
            case 5 -> code_forces.question5.Main.test(input);
            case 6 -> code_forces.question6.Main.test(input);
            case 7 -> code_forces.question7.Main.test(input);
            case 8 -> code_forces.question8.Main.test(input);
            case 9 -> code_forces.question9.Main.test(input);
            case 10 -> code_forces.question10.Main.test(input);
            default -> throw new IllegalArgumentException("Unexpected value: " + questionNumber);
        };

        System.out.println("\nOutput:\n");
        System.out.println(result);

        if (result.equals(expectedOutput)) {
            System.out.println("\nAll testcases passed.");
        } else {
            System.out.println("\nTestcase failed.\n");

            String expectedHeader = "Expected";
            String resultHeader = "Result";

            String[] r1 = result.split("\n");
            String[] r2 = expectedOutput.split("\n");

            int maxLength = Math.max(resultHeader.length(), expectedHeader.length());

            for (String s : r1) {
                maxLength = Math.max(maxLength, s.length());
            }

            for (String s : r2) {
                maxLength = Math.max(maxLength, s.length());
            }

            String separatorSpace = " ".repeat(7);

            int n = Math.max(r1.length, r2.length);

            System.out.print(format(expectedHeader, maxLength));

            System.out.print(separatorSpace);
            System.out.print("->");
            System.out.print(separatorSpace);

            System.out.println(format(resultHeader, maxLength));
            System.out.println();

            for (int i = 0; i < n; i++) {

                String expected = "null";
                if (i < r2.length) {
                    expected = r2[i];
                }
                System.out.print(format(expected, maxLength));

                System.out.print(separatorSpace);
                System.out.print("->");
                System.out.print(separatorSpace);

                String output = "null";
                if (i < r1.length) {
                    output = r1[i];
                }

                System.out.print(format(output, maxLength));

                String sign = "✅";
                if (i >= r1.length || i >= r2.length || !r1[i].equals(r2[i])) {
                    sign = "❌";
                }

                System.out.println(sign);
            }

            System.out.println("\nTestcase failed.");
        }
    }

    static String format(String target, int maxLength) {
        return "["
                .concat(target)
                .concat("]")
                .concat(
                        " ".repeat(
                                Math.max(0, maxLength - target.length())
                        )
                );
    }
}
