import java.util.HashSet;
public class OnlyDsaHashSet_4 {
// /* Question 1 --> Is Contains Duplicate */
    public static boolean isDuplicate(int [] arr){
        HashSet <Integer> set = new HashSet<>();
        for(int n : arr){
            if(set.contains(n)){
                return true;
            }
            set.add(n);
        }
        return false;
    }

    public static void main(String[]args){
        // /* Question 1 --> Insert element to HashSet */
        // HashSet<Integer> set = new HashSet<>();
        // set.add(2);
        // set.add(5);
        // set.add(8);
        // set.add(8);
        // set.add(2);
        // set.add(9);
        // System.out.println(set);

        // /* Question 1 --> Is Contains Duplicate */
        int [] arr = {1,2,3,4};
        System.out.println("Is Duplicate --> " + isDuplicate(arr));
    }
}
