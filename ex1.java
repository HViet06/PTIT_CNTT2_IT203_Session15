package SS15;

import java.util.Stack;

public class ex1 {
    static class EditAction {
        private String description;
        private String time;

        public EditAction(String description, String time) {
            this.description = description;
            this.time = time;
        }

        public String getDescription() {
            return description;
        }

        public String getTime() {
            return time;
        }

        @Override
        public String toString() {
            return "[" + time + "] " + description;
        }
    }

    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("Đã thêm: " + action);
        displayHistory();
    }
    public EditAction undoEdit() {
        if (!history.isEmpty()) {
            EditAction removed = history.pop();
            System.out.println("Undo: " + removed);
            displayHistory();
            return removed;
        } else {
            System.out.println("Không có chỉnh sửa để undo.");
            return null;
        }
    }

    public EditAction getLatestEdit() {
        if (!history.isEmpty()) {
            return history.peek();
        }
        return null;
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("Stack đang trống.");
            return;
        }

        System.out.println("---- Lịch sử chỉnh sửa (cũ -> mới) ----");
        for (EditAction action : history) {
            System.out.println(action);
        }
        System.out.println("---------------------------------------");
    }
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();
        history.addEdit(new EditAction("Thêm chẩn đoán viêm họng", "09:00"));
        history.addEdit(new EditAction("Cập nhật đơn thuốc", "09:10"));
        history.addEdit(new EditAction("Chỉnh sửa liều lượng thuốc", "09:20"));

        System.out.println("Chỉnh sửa gần nhất (peek): " + history.getLatestEdit());

        history.undoEdit();
    }
}