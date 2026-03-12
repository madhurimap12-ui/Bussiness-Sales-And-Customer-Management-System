import java.util.*;

// ============================================================
//   BUSINESS SALES & CUSTOMER MANAGEMENT SYSTEM
//   Covers: CO1 - CO6 | DSA Concepts in One File
// ============================================================

public class BusinessSalesSystem {

    // ─────────────────────────────────────────────
    //  CUSTOMER MODEL
    // ─────────────────────────────────────────────
    static class Customer {
        int id;
        String name;
        double totalSpent;

        Customer(int id, String name, double totalSpent) {
            this.id = id;
            this.name = name;
            this.totalSpent = totalSpent;
        }

        @Override
        public String toString() {
            return String.format("Customer[ID=%d, Name=%-12s, Spent=₹%.2f]", id, name, totalSpent);
        }
    }

    // ─────────────────────────────────────────────
    //  CO2 ─ SINGLY LINKED LIST (Order History)
    // ─────────────────────────────────────────────
    static class OrderNode {
        String order;
        OrderNode next;

        OrderNode(String order) {
            this.order = order;
            this.next = null;
        }
    }

    static class OrderHistory {
        OrderNode head;

        void addOrder(String order) {
            OrderNode newNode = new OrderNode(order);
            if (head == null) { head = newNode; return; }
            OrderNode curr = head;
            while (curr.next != null) curr = curr.next;
            curr.next = newNode;
        }

        void display() {
            OrderNode curr = head;
            int i = 1;
            while (curr != null) {
                System.out.println("   Order " + i++ + ": " + curr.order);
                curr = curr.next;
            }
        }
    }

    // ─────────────────────────────────────────────
    //  CO3 ─ STACK (Balanced Discount Expression)
    // ─────────────────────────────────────────────
    static class ExpressionStack {
        Stack<Character> stack = new Stack<>();

        boolean isBalanced(String expr) {
            stack.clear();
            for (char c : expr.toCharArray()) {
                if (c == '(' || c == '[' || c == '{') stack.push(c);
                else if (c == ')' || c == ']' || c == '}') {
                    if (stack.isEmpty()) return false;
                    char top = stack.pop();
                    if ((c == ')' && top != '(') ||
                        (c == ']' && top != '[') ||
                        (c == '}' && top != '{')) return false;
                }
            }
            return stack.isEmpty();
        }
    }

    // ─────────────────────────────────────────────
    //  CO3 ─ CIRCULAR QUEUE (Customer Service)
    // ─────────────────────────────────────────────
    static class CircularQueue {
        String[] queue;
        int front, rear, size, capacity;

        CircularQueue(int cap) {
            capacity = cap;
            queue = new String[cap];
            front = rear = size = 0;
        }

        boolean enqueue(String customer) {
            if (size == capacity) { System.out.println("   ⚠ Queue Full!"); return false; }
            queue[rear] = customer;
            rear = (rear + 1) % capacity;
            size++;
            return true;
        }

        String dequeue() {
            if (size == 0) return null;
            String c = queue[front];
            front = (front + 1) % capacity;
            size--;
            return c;
        }

        void display() {
            if (size == 0) { System.out.println("   Queue is empty."); return; }
            int idx = front;
            for (int i = 0; i < size; i++) {
                System.out.println("   Waiting: " + queue[idx]);
                idx = (idx + 1) % capacity;
            }
        }
    }

    // ─────────────────────────────────────────────
    //  CO4 ─ HASH TABLE (Fast Customer Lookup)
    // ─────────────────────────────────────────────
    static class CustomerHashTable {
        HashMap<Integer, Customer> table = new HashMap<>();

        void addCustomer(Customer c) { table.put(c.id, c); }

        Customer lookup(int id) { return table.getOrDefault(id, null); }

        void displayAll() {
            table.values().forEach(c -> System.out.println("   " + c));
        }
    }

    // ─────────────────────────────────────────────
    //  CO3 ─ PRIORITY QUEUE (High-Value Customers)
    // ─────────────────────────────────────────────
    static class CustomerPriorityQueue {
        PriorityQueue<Customer> pq;

        CustomerPriorityQueue() {
            // Max-heap: highest spender has top priority
            pq = new PriorityQueue<>((a, b) -> Double.compare(b.totalSpent, a.totalSpent));
        }

        void add(Customer c) { pq.offer(c); }

        void displayTop3() {
            List<Customer> temp = new ArrayList<>();
            int count = 0;
            System.out.println("   Top High-Value Customers (Priority Order):");
            while (!pq.isEmpty() && count++ < 3) {
                Customer c = pq.poll();
                System.out.println("   #" + count + " → " + c);
                temp.add(c);
            }
            pq.addAll(temp); // restore
        }
    }

    // ─────────────────────────────────────────────
    //  CO1 ─ SORTING ALGORITHMS
    // ─────────────────────────────────────────────

    // Bubble Sort – O(n²)
    static double[] bubbleSort(double[] arr) {
        double[] a = arr.clone();
        int n = a.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (a[j] > a[j + 1]) { double t = a[j]; a[j] = a[j+1]; a[j+1] = t; }
        return a;
    }

    // Selection Sort – O(n²)
    static double[] selectionSort(double[] arr) {
        double[] a = arr.clone();
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++)
                if (a[j] < a[minIdx]) minIdx = j;
            double t = a[minIdx]; a[minIdx] = a[i]; a[i] = t;
        }
        return a;
    }

    // Merge Sort – O(n log n)
    static double[] mergeSort(double[] arr) {
        if (arr.length <= 1) return arr;
        int mid = arr.length / 2;
        double[] left  = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        double[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));
        return merge(left, right);
    }

    static double[] merge(double[] l, double[] r) {
        double[] res = new double[l.length + r.length];
        int i = 0, j = 0, k = 0;
        while (i < l.length && j < r.length)
            res[k++] = (l[i] <= r[j]) ? l[i++] : r[j++];
        while (i < l.length) res[k++] = l[i++];
        while (j < r.length) res[k++] = r[j++];
        return res;
    }

    // ─────────────────────────────────────────────
    //  CO1 ─ SEARCHING ALGORITHMS
    // ─────────────────────────────────────────────

    // Linear Search – O(n)
    static int linearSearch(Customer[] customers, int targetId) {
        for (int i = 0; i < customers.length; i++)
            if (customers[i].id == targetId) return i;
        return -1;
    }

    // Binary Search (sorted by ID) – O(log n)
    static int binarySearch(Customer[] customers, int targetId) {
        int lo = 0, hi = customers.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (customers[mid].id == targetId) return mid;
            else if (customers[mid].id < targetId) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    // ─────────────────────────────────────────────
    //  UTILITY ─ Print Banner
    // ─────────────────────────────────────────────
    static void banner(String title) {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.printf( "║  %-44s║%n", title);
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    // ─────────────────────────────────────────────
    //  MAIN METHOD
    // ─────────────────────────────────────────────
    public static void main(String[] args) {

        System.out.println("══════════════════════════════════════════════════");
        System.out.println("   BUSINESS SALES & CUSTOMER MANAGEMENT SYSTEM   ");
        System.out.println("══════════════════════════════════════════════════");

        // ── Sample Data ──
        Customer[] customers = {
            new Customer(101, "Alice",   45000),
            new Customer(102, "Bob",     12000),
            new Customer(103, "Charlie", 78000),
            new Customer(104, "Diana",   33000),
            new Customer(105, "Ethan",   91000),
        };

        // ════════════════════════════════════════════
        //  CO2 ─ LINKED LIST: Order History
        // ════════════════════════════════════════════
        banner("CO2 | Linked List – Order History");
        OrderHistory history = new OrderHistory();
        history.addOrder("Laptop - ₹55,000");
        history.addOrder("Mouse  - ₹1,200");
        history.addOrder("Monitor- ₹18,500");
        System.out.println("  Alice's Order History:");
        history.display();

        // ════════════════════════════════════════════
        //  CO3 ─ STACK: Discount Formula Validation
        // ════════════════════════════════════════════
        banner("CO3 | Stack – Discount Formula Check");
        ExpressionStack es = new ExpressionStack();
        String[] formulas = {
            "(Price * (1 - Discount))",
            "((Tax + Price) * [1.08])",
            "(Price * {1 - Discount])"
        };
        for (String f : formulas) {
            System.out.printf("  %-35s → %s%n", f,
                es.isBalanced(f) ? "✅ Valid" : "❌ Invalid (Unbalanced)");
        }

        // ════════════════════════════════════════════
        //  CO3 ─ CIRCULAR QUEUE: Customer Service
        // ════════════════════════════════════════════
        banner("CO3 | Circular Queue – Service Desk");
        CircularQueue cq = new CircularQueue(4);
        System.out.println("  Enqueuing customers to service desk:");
        cq.enqueue("Alice"); cq.enqueue("Bob");
        cq.enqueue("Charlie"); cq.enqueue("Diana");
        cq.enqueue("Ethan");  // ← should show Queue Full
        System.out.println("\n  Current Queue:");
        cq.display();
        System.out.println("\n  Serving: " + cq.dequeue());
        System.out.println("  Serving: " + cq.dequeue());
        System.out.println("\n  Remaining Queue:");
        cq.display();

        // ════════════════════════════════════════════
        //  CO4 ─ HASH TABLE: Fast Customer Lookup
        // ════════════════════════════════════════════
        banner("CO4 | Hash Table – Customer Lookup");
        CustomerHashTable ht = new CustomerHashTable();
        for (Customer c : customers) ht.addCustomer(c);

        System.out.println("  All Registered Customers:");
        ht.displayAll();
        System.out.println();
        int searchId = 103;
        Customer found = ht.lookup(searchId);
        System.out.println("  Lookup ID=" + searchId + " → " + (found != null ? found : "Not Found"));
        searchId = 999;
        found = ht.lookup(searchId);
        System.out.println("  Lookup ID=" + searchId + " → " + (found != null ? found : "Not Found ❌"));

        // ════════════════════════════════════════════
        //  CO3 ─ PRIORITY QUEUE (MAX-HEAP): VIP
        // ════════════════════════════════════════════
        banner("CO3 | Priority Queue – VIP Customers");
        CustomerPriorityQueue cpq = new CustomerPriorityQueue();
        for (Customer c : customers) cpq.add(c);
        cpq.displayTop3();

        // ════════════════════════════════════════════
        //  CO1 ─ SORTING: Sales Data Analysis
        // ════════════════════════════════════════════
        banner("CO1 | Sorting – Sales Trend Analysis");
        double[] sales = {45000, 12000, 78000, 33000, 91000};
        System.out.println("  Original  Sales: " + Arrays.toString(sales));

        double[] bubble    = bubbleSort(sales);
        double[] selection = selectionSort(sales);
        double[] merge     = mergeSort(sales);

        System.out.println("  Bubble    Sort : " + Arrays.toString(bubble));
        System.out.println("  Selection Sort : " + Arrays.toString(selection));
        System.out.println("  Merge     Sort : " + Arrays.toString(merge));
        System.out.printf("  Highest Sale   : ₹%.0f  |  Lowest: ₹%.0f%n",
                           merge[merge.length-1], merge[0]);

        // ════════════════════════════════════════════
        //  CO1 ─ SEARCHING: Find Customer by ID
        // ════════════════════════════════════════════
        banner("CO1 | Searching – Find Customer by ID");
        int target = 104;
        int linIdx = linearSearch(customers, target);
        System.out.printf("  Linear Search  ID=%d → %s%n", target,
                           linIdx >= 0 ? customers[linIdx].name : "Not Found");

        // Sort by ID for binary search
        Customer[] sorted = customers.clone();
        Arrays.sort(sorted, Comparator.comparingInt(c -> c.id));
        int binIdx = binarySearch(sorted, target);
        System.out.printf("  Binary Search  ID=%d → %s%n", target,
                           binIdx >= 0 ? sorted[binIdx].name : "Not Found");

        // ════════════════════════════════════════════
        //  CO1 ─ BIG-O COMPLEXITY SUMMARY
        // ════════════════════════════════════════════
        banner("CO1 | Big-O Complexity Summary");
        System.out.println("  Algorithm         Best      Average   Worst");
        System.out.println("  ────────────────────────────────────────────");
        System.out.println("  Bubble Sort       O(n)      O(n²)     O(n²)");
        System.out.println("  Selection Sort    O(n²)     O(n²)     O(n²)");
        System.out.println("  Merge Sort        O(nlogn)  O(nlogn)  O(nlogn)");
        System.out.println("  Linear Search     O(1)      O(n)      O(n)");
        System.out.println("  Binary Search     O(1)      O(logn)   O(logn)");
        System.out.println("  Hash Lookup       O(1)      O(1)      O(n)");
        System.out.println("  Priority Queue    O(1)      O(logn)   O(logn)");

        System.out.println("\n══════════════════════════════════════════════════");
        System.out.println("        ALL CO's DEMONSTRATED SUCCESSFULLY!       ");
        System.out.println("══════════════════════════════════════════════════");
    }
}
