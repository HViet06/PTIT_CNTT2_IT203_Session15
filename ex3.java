package SS15;

import java.util.Stack;

public class ex3 {
    private Stack<String> stack = new Stack<>();
    public boolean checkProcess(String[] actions) {
        reset();
        for (int i = 0; i < actions.length; i++) {
            String action = actions[i];
            if (action.equals("PUSH")) {
                stack.push("Phát thuốc");
            }
            else if (action.equals("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("Sai tại bước " + (i + 1) + ": POP khi chưa phát thuốc.");
                    return false;
                }
                stack.pop();
            }
            else {
                System.out.println("Thao tác không hợp lệ tại bước " + (i + 1));
                return false;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Kết thúc ca trực nhưng vẫn còn thuốc chưa hoàn tất.");
            return false;
        }

        System.out.println("Quy trình hợp lệ.");
        return true;
    }

    public void reset() {
        stack.clear();
    }

    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] process1 = {"PUSH", "PUSH", "POP", "POP"};
        String[] process2 = {"PUSH", "POP", "POP"};
        String[] process3 = {"PUSH", "PUSH", "POP"};

        System.out.println("Kiểm tra quy trình 1:");
        checker.checkProcess(process1);

        System.out.println("\nKiểm tra quy trình 2:");
        checker.checkProcess(process2);

        System.out.println("\nKiểm tra quy trình 3:");
        checker.checkProcess(process3);
    }
}