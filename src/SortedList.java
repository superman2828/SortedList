import java.util.ArrayList;

public class SortedList {
    private ArrayList<String> list;

    public SortedList() {
        list = new ArrayList<>();
    }

    public void add(String value) {
        int result = binarySearch(value);
        int insertIndex;

        if (result >= 0) {
            insertIndex = result;   // already exists
        }
        else {
            insertIndex = -(result + 1); // insertion point
        }

        list.add(insertIndex, value);
    }

    public int search(String key) {
        return binarySearch(key);
    }

    public ArrayList<String> getList() {
        return list;
    }

    private int binarySearch(String key) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {

            int mid = (low + high) / 2;
            int cmp = key.compareTo(list.get(mid));

            if (cmp == 0) {
                return mid; // found
            }
            else if (cmp < 0) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return -(low + 1);
    }

    public String toString() {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < list.size(); i++) {
            sb.append(i).append(": ").append(list.get(i)).append("\n");
        }

        return sb.toString();
    }
}
