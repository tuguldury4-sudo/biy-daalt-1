import java.util.*;

public class Solutions {

    // ===== 1. Majority Element (хэсэгчлэх арга) =====
    static int majority(int[] a) {
        return majorityRec(a, 0, a.length - 1);
    }

    private static int majorityRec(int[] a, int lo, int hi) {
        if (lo == hi) return a[lo];
        int mid = lo + (hi - lo) / 2;
        int left = majorityRec(a, lo, mid);
        int right = majorityRec(a, mid + 1, hi);
        if (left == right) return left;
        int lc = count(a, left, lo, hi);
        int rc = count(a, right, lo, hi);
        return lc > rc ? left : right;
    }

    private static int count(int[] a, int v, int lo, int hi) {
        int c = 0;
        for (int i = lo; i <= hi; i++) if (a[i] == v) c++;
        return c;
    }

    // ===== 2. Sorted Array to BST =====
    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    static TreeNode sortedArrayToBST(int[] a) {
        return build(a, 0, a.length - 1);
    }

    private static TreeNode build(int[] a, int lo, int hi) {
        if (lo > hi) return null;
        int mid = lo + (hi - lo) / 2;
        TreeNode n = new TreeNode(a[mid]);
        n.left = build(a, lo, mid - 1);
        n.right = build(a, mid + 1, hi);
        return n;
    }

    // ===== 3. Longest Nice Substring =====
    static String longestNice(String s) {
        return niceRec(s, 0, s.length());
    }

    private static String niceRec(String s, int l, int r) {
        if (r - l < 2) return "";
        Set<Character> set = new HashSet<>();
        for (int i = l; i < r; i++) set.add(s.charAt(i));
        for (int i = l; i < r; i++) {
            char c = s.charAt(i);
            if (!set.contains(Character.toLowerCase(c)) || !set.contains(Character.toUpperCase(c))) {
                String a = niceRec(s, l, i);
                String b = niceRec(s, i + 1, r);
                return a.length() >= b.length() ? a : b;
            }
        }
        return s.substring(l, r);
    }

    // ===== 4. Different Ways to Add Parentheses =====
    private static Map<String, List<Integer>> memo = new HashMap<>();

    static List<Integer> diffWays(String expr) {
        memo.clear();
        return ways(expr);
    }

    private static List<Integer> ways(String e) {
        List<Integer> cached = memo.get(e);
        if (cached != null) return cached;
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < e.length(); i++) {
            char c = e.charAt(i);
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> L = ways(e.substring(0, i));
                List<Integer> R = ways(e.substring(i + 1));
                for (int x : L)
                    for (int y : R)
                        res.add(c == '+' ? x + y : c == '-' ? x - y : x * y);
            }
        }
        if (res.isEmpty()) res.add(Integer.parseInt(e));
        memo.put(e, res);
        return res;
    }

    // ===== 5. Construct Binary Tree from Preorder and Inorder =====
    private static int preIdx;
    private static Map<Integer, Integer> inPos;

    static TreeNode buildTree(int[] pre, int[] in) {
        inPos = new HashMap<>();
        for (int i = 0; i < in.length; i++) inPos.put(in[i], i);
        preIdx = 0;
        return buildRec(pre, 0, in.length - 1);
    }

    private static TreeNode buildRec(int[] pre, int lo, int hi) {
        if (lo > hi) return null;
        TreeNode root = new TreeNode(pre[preIdx++]);
        int m = inPos.get(root.val);
        root.left = buildRec(pre, lo, m - 1);
        root.right = buildRec(pre, m + 1, hi);
        return root;
    }

    // ===== Туслах функцүүд =====
    static void preorder(TreeNode t, List<Integer> out) {
        if (t == null) return;
        out.add(t.val); preorder(t.left, out); preorder(t.right, out);
    }
    static void inorder(TreeNode t, List<Integer> out) {
        if (t == null) return;
        inorder(t.left, out); out.add(t.val); inorder(t.right, out);
    }
    static int height(TreeNode t) {
        return t == null ? 0 : 1 + Math.max(height(t.left), height(t.right));
    }

    static int fails = 0;
    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) fails++;
    }

    public static void main(String[] args) {
        // --- Тестүүд ---
        check("Majority [3,2,3] -> 3", majority(new int[]{3, 2, 3}) == 3);
        check("Majority [2,2,1,1,1,2,2] -> 2", majority(new int[]{2, 2, 1, 1, 1, 2, 2}) == 2);
        check("Majority [7] -> 7", majority(new int[]{7}) == 7);

        TreeNode t = sortedArrayToBST(new int[]{-10, -3, 0, 5, 9});
        List<Integer> io = new ArrayList<>(); inorder(t, io);
        check("BST [-10,-3,0,5,9] root=0, inorder sorted", t.val == 0 && io.equals(Arrays.asList(-10, -3, 0, 5, 9)));
        check("BST [] -> null", sortedArrayToBST(new int[]{}) == null);
        check("BST [1,3] height 2", height(sortedArrayToBST(new int[]{1, 3})) == 2);

        check("Nice YazaAay -> aAa", longestNice("YazaAay").equals("aAa"));
        check("Nice Bb -> Bb", longestNice("Bb").equals("Bb"));
        check("Nice c -> \"\"", longestNice("c").equals(""));
        check("Nice dDzeE -> dD", longestNice("dDzeE").equals("dD"));

        List<Integer> w = diffWays("2-1-1"); Collections.sort(w);
        check("Ways 2-1-1 -> [0,2]", w.equals(Arrays.asList(0, 2)));
        w = diffWays("2*3-4*5"); Collections.sort(w);
        check("Ways 2*3-4*5 -> [-34,-14,-10,-10,10]", w.equals(Arrays.asList(-34, -14, -10, -10, 10)));
        check("Ways 5 -> [5]", diffWays("5").equals(Arrays.asList(5)));

        TreeNode b = buildTree(new int[]{3, 9, 20, 15, 7}, new int[]{9, 3, 15, 20, 7});
        check("Build root=3, right=20", b.val == 3 && b.right.val == 20 && b.left.val == 9);
        List<Integer> p = new ArrayList<>(); preorder(b, p);
        check("Build preorder restored", p.equals(Arrays.asList(3, 9, 20, 15, 7)));
        check("Build [-1],[-1] -> -1", buildTree(new int[]{-1}, new int[]{-1}).val == -1);
        System.out.println("Failed tests: " + fails);

        // --- Хугацаа, санах ой ---
        System.out.println("\n--- Benchmark (Java " + System.getProperty("java.version") + ") ---");
        Random rnd = new Random(42);

        int n = 1_000_000;
        int[] maj = new int[n];
        for (int i = 0; i < n; i++) maj[i] = (i % 2 == 0) ? 7 : rnd.nextInt(1000);
        bench("Majority n=1e6", 7, () -> majority(maj));

        int[] sorted = new int[n];
        for (int i = 0; i < n; i++) sorted[i] = i;
        bench("BST n=1e6", 5, () -> sortedArrayToBST(sorted));

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5000; i++) sb.append('a');
        String worst = sb.toString();
        bench("Nice worst 'a'*5000", 5, () -> longestNice(worst));

        StringBuilder rs = new StringBuilder();
        for (int i = 0; i < 100000; i++) rs.append((char) (rnd.nextBoolean() ? 'a' + rnd.nextInt(3) : 'A' + rnd.nextInt(3)));
        String rstr = rs.toString();
        bench("Nice random n=1e5", 5, () -> longestNice(rstr));

        String ex = "1+2*3-4*5+6-7*8+9-1"; // 9 оператор
        bench("Ways 9 operators", 7, () -> diffWays(ex).size());
        System.out.println("   results = " + diffWays(ex).size());

        int m = 3000; // зүүн хэлбийсэн мод
        int[] pre = new int[m], in = new int[m];
        for (int i = 0; i < m; i++) { pre[i] = m - i; in[i] = i + 1; }
        bench("Build left-skewed n=3000", 7, () -> buildTree(pre, in));

        int k = 100000; // санамсаргүй тэнцвэртэй: BST-ээс үүсгэв
        TreeNode big = sortedArrayToBST(Arrays.copyOf(sorted, k));
        List<Integer> bp = new ArrayList<>(), bi = new ArrayList<>();
        preorder(big, bp); inorder(big, bi);
        int[] pre2 = bp.stream().mapToInt(Integer::intValue).toArray();
        int[] in2 = bi.stream().mapToInt(Integer::intValue).toArray();
        bench("Build balanced n=1e5", 7, () -> buildTree(pre2, in2));
    }

    static volatile Object sink;

    static void bench(String name, int reps, java.util.function.Supplier<Object> f) {
        for (int i = 0; i < 3; i++) sink = f.get();      // халаалт
        long best = Long.MAX_VALUE, tot = 0;
        for (int i = 0; i < reps; i++) {
            long s = System.nanoTime();
            sink = f.get();
            long d = System.nanoTime() - s;
            tot += d; best = Math.min(best, d);
        }
        System.gc();
        long before = usedMem();
        Object keep = f.get();
        long after = usedMem();
        sink = keep;
        System.out.printf("%-26s avg=%9.3f ms  best=%9.3f ms  heap+=%7.2f MB%n",
                name, tot / 1e6 / reps, best / 1e6, Math.max(0, after - before) / 1048576.0);
    }

    static long usedMem() {
        Runtime r = Runtime.getRuntime();
        return r.totalMemory() - r.freeMemory();
    }
}