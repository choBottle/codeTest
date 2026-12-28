import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        int n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            String s = sc.next();

            switch(s) {
                case "push_back" :
                    int j = sc.nextInt();
                    list.add(j);
                    break;
                case "pop_back" :
                    list.remove(list.size()-1);
                    break;
                case "get" :
                    int k = sc.nextInt();
                    System.out.println(list.get(k-1));
                    break;
                case "size" :
                    System.out.println(list.size());
                    break;
            }
        }
    }
}