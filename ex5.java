package SS15;

import java.util.PriorityQueue;
import java.util.Comparator;

public class ex5 {

    static class EmergencyPatient {
        private String id;
        private String name;
        private int priority;
        private long order;

        public EmergencyPatient(String id, String name, int priority, long order) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.order = order;
        }

        public int getPriority() {
            return priority;
        }

        public long getOrder() {
            return order;
        }

        @Override
        public String toString() {
            String level = (priority == 1) ? "Cấp cứu" : "Thông thường";
            return id + " - " + name + " - " + level;
        }
    }

    private PriorityQueue<EmergencyPatient> queue;
    private long counter = 0;

    public EmergencyQueue() {
        queue = new PriorityQueue<>(new Comparator<EmergencyPatient>() {
            @Override
            public int compare(EmergencyPatient p1, EmergencyPatient p2) {
                if (p1.getPriority() != p2.getPriority()) {
                    return p1.getPriority() - p2.getPriority();
                }
                return Long.compare(p1.getOrder(), p2.getOrder());
            }
        });
    }

    public void addPatient(EmergencyPatient p) {
        queue.offer(p);
        System.out.println("Đã thêm: " + p);
    }

    public EmergencyPatient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không còn bệnh nhân.");
            return null;
        }
        EmergencyPatient p = queue.poll();
        System.out.println("Đang khám: " + p);
        return p;
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        System.out.println("Danh sách bệnh nhân chờ:");
        for (EmergencyPatient p : queue) {
            System.out.println(p);
        }
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        EmergencyQueue eq = new EmergencyQueue();

        eq.addPatient(new EmergencyPatient("BN01", "Nguyễn Văn A", 2, eq.counter++));
        eq.addPatient(new EmergencyPatient("BN02", "Trần Thị B", 1, eq.counter++));
        eq.addPatient(new EmergencyPatient("BN03", "Lê Văn C", 2, eq.counter++));
        eq.addPatient(new EmergencyPatient("BN04", "Phạm Thị D", 1, eq.counter++));

        eq.displayQueue();

        eq.callNextPatient();
        eq.callNextPatient();
        eq.callNextPatient();
        eq.callNextPatient();
    }
}