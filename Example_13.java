class Set<E> {
    final int MaxSize = 100;
    E[] data;
    int size;

    @SuppressWarnings("unchecked")
    public Set() {
        data = (E[]) new Object[MaxSize];
        size = 0;
    }

    public int getsize() {
        return size;
    }

    public E get(int i) {
        return data[i];
    }

    public boolean IsIn(E e) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(e)) {
                return true;
            }
        }
        return false;
    }

    public boolean add(E e) {
        if (IsIn(e)) return false;
        if (size >= MaxSize) return false;
        data[size] = e;
        size++;
        return true;
    }

    public boolean delete(E e) {
        int i = 0;
        while (i < size && !data[i].equals(e)) i++;
        if (i >= size) return false;
        for (int j = i; j < size - 1; j++) {
            data[j] = data[j + 1];
        }
        size--;
        return true;
    }

    public void display() {
        if (size == 0) {
            System.out.println("{}");
            return;
        }
        System.out.print("{");
        for (int i = 0; i < size; i++) {
            if (i == 0) System.out.print(data[i]);
            else System.out.print(", " + data[i]);
        }
        System.out.println("}");
    }

    public static <E> Set<E> Union(Set<E> s1, Set<E> s2) {
        Set<E> s3 = new Set<E>();
        for (int i = 0; i < s1.getsize(); i++)
            s3.add(s1.get(i));
        for (int i = 0; i < s2.getsize(); i++) {
            if (!s1.IsIn(s2.get(i))) s3.add(s2.get(i));
        }
        return s3;
    }

    public static <E> Set<E> Intersection(Set<E> s1, Set<E> s2) {
        Set<E> s3 = new Set<E>();
        for (int i = 0; i < s1.getsize(); i++) {
            if (s2.IsIn(s1.get(i))) s3.add(s1.get(i));
        }
        return s3;
    }

    public static <E> Set<E> Difference(Set<E> s1, Set<E> s2) {
        Set<E> s3 = new Set<E>();
        for (int i = 0; i < s1.getsize(); i++) {
            if (!s2.IsIn(s1.get(i))) s3.add(s1.get(i));
        }
        return s3;
    }
}



public class Example_13 {
    public static void main(String[] args) {
        Set<Integer> s1 = new Set<>();
        s1.add(1);
        s1.add(4);
        s1.add(2);
        s1.add(6);
        s1.add(8);
        System.out.print("集合 s1: ");
        s1.display();

        Set<Integer> s2 = new Set<>();
        s2.add(2);
        s2.add(5);
        s2.add(3);
        s2.add(6);
        System.out.print("集合 s2: ");
        s2.display();

        System.out.println("集合 s1 和 s2 的并集 -> s3");
        Set<Integer> s3 = Set.Union(s1, s2);
        System.out.print("集合 s3: ");
        s3.display();

        System.out.println("集合 s1 和 s2 的差集 -> s4");
        Set<Integer> s4 = Set.Difference(s1, s2);
        System.out.print("集合 s4: ");
        s4.display();

        System.out.println("集合 s1 和 s2 的交集 -> s5");
        Set<Integer> s5 = Set.Intersection(s1, s2);
        System.out.print("集合 s5: ");
        s5.display();
    }
}