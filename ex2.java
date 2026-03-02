package SS15;

import java.util.LinkedList;
import java.util.Queue;

public class ex2 {

    static class Patient {
        private String id;
        private String name;
        private int age;

        public Patient(String id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }
        public int getAge() {
            return age;
        }

        @Override
        public String toString() {
            return id + " - " + name + " - " + age + " tuổi";
        }
    }

    private Queue<Patient> queue = new LinkedList<>();

    public void addPatient(Patient p) {
        queue.offer(p);
        System.out.println("Đã thêm: " + p);
        displayQueue();
    }

    public Patient callNextPatient() {
        if (queue.isEmpty()) {
            System.out.println("Không còn bệnh nhân.");
            return null;
        }
        Patient p = queue.poll();
        System.out.println("Đang khám: " + p);
        displayQueue();
        return p;
    }

    public Patient peekNextPatient() {
        if (queue.isEmpty()) {
            return null;
        }
        return queue.peek();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Danh sách chờ trống.");
            return;
        }

        System.out.println("Danh sách bệnh nhân đang chờ:");
        for (Patient p : queue) {
            System.out.println(p);
        }
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        PatientQueue pq = new PatientQueue();
        pq.addPatient(new Patient("BN01", "Nguyễn Văn A", 30));
        pq.addPatient(new Patient("BN02", "Trần Thị B", 25));
        pq.addPatient(new Patient("BN03", "Lê Văn C", 40));
        System.out.println("Bệnh nhân tiếp theo: " + pq.peekNextPatient());
        pq.callNextPatient();
        pq.callNextPatient();
    }
}