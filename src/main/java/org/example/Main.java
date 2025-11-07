package org.example;

import java.util.*;

import static jdk.internal.org.jline.utils.Colors.s;

public class Main {

    public static int[] twosun(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (map.containsKey(need)) {
                return new int[]{ map.get(need), i };
            }
            map.put(nums[i], i);
        }
        return new int[0];
    }

    public static int maxArray (int[] nums){
        int maxArray = nums[0];
        int curentSum = 0;
        for (int num : nums){
            curentSum += num;
            if(curentSum > maxArray){
                maxArray = curentSum;
            }if (curentSum < 0){
                curentSum = 0;
            }
        }
        return maxArray;
    }
    public static int sortArray (int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            int min = i;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] < nums[min]) {
                    min = j;
                }
            }
            int tmp = nums[i];
            nums[i] = nums[min];
            nums[min] = tmp;
        }
        return nums;
    }
    public class Listnode{
        int val;
        Listnode next;
        Listnode(int val){this.val = val;}
    }
    public Listnode megreTwoList(Listnode list1, Listnode list2){
        Listnode dummy = new Listnode(-1);
        Listnode current = dummy;

        while (list1!=null && list2!=null){
            if (list1.val < list2.val){
                current.next = list1;
                list1 = list1.next;
            }else {
                current.next = list2;
                list2 = list2.next;
            }
            if (list1!=null){
                current.next = list1;
            }else {
                current.next=list2;
                return dummy.next;
            }
        }
    }
    public boolean isVaild(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                    return false; // sai cặp

                }
            }
        }
        return stack.isEmpty();
    }

    public static int maxProfit(int[] prices){
        int minPrices = prices[0];
        int maxPrices = 0;
        for (int i =0; i<prices.length;i++){
            if (prices[i] < minPrices){
                minPrices = prices[i];
            }else{
                int profit = prices[i] - minPrices;
                if (profit >maxPrices){
                    maxPrices = profit;
                }
            }
        }
        return maxPrices;
    }
    public static int  majorityElement(int[] nums){
        HashMap <Integer,Integer> map= new HashMap<>();
        int n = nums.length;

        for (int num : nums){
            map.put(num, map.getOrDefault(num, 0) +1);
            if (map.get(num) > n/2){
                return num;
            }
        }
        return -1;
    }
    public static boolean containsDuplicate(int[] nums){
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums){
            if (set.contains(num)){
                return true;
            }
            set.add(num);
        }
        return false;
    }
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] count = new int[26]; // đếm a..z

        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        for (char c : t.toCharArray()) {
            count[c - 'a']--;
        }
        for (int n : count) {
            if (n != 0) return false;
        }
        return true;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
       HashMap<String, List<String>> map = new HashMap<>();

       for (String s : strs){
           char[] a = s.toCharArray();
           Arrays.sort(a);
           String key = new String(a);

           if (!map.containsKey(key)){
               map.put(key,new ArrayList<>());
           }
           map.get(key).add(s);
       }
       return new ArrayList<>(map.values());
    }
    public int topKFrequent(int[] nums, int k){
            HashMap<Integer,Integer> map = new HashMap<>();
            for (int num : nums){
                map.put(num, map.getOrDefault(num, 0)+1 );
            }

            PriorityQueue<Map.Entry<Integer,Integer>> pq =
                    new PriorityQueue<>((a,b) -> a.getValue() - b.getValue());

            for (Map.Entry<Integer,Integer> entry : map.entrySet()){
                pq.add(entry);
                if (pq.size() < k) pq.poll();
            }
            int[] result = new int[k];
            for (int i = k-1; i>=0;i--){
                result[i] = pq.poll().getKey();
            }
            return result;

    }
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> re = new ArrayList<>();

        // B1: Đếm tần suất nums1
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // B2: Duyệt nums2 và trừ dần
        for (int num : nums2) {
            if (map.getOrDefault(num, 0) > 0) {
                re.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        // ✅ B3: Chuyển ArrayList -> mảng int[]
        int[] n = new int[re.size()];
        for (int i = 0; i < re.size(); i++) {
            n[i] = re.get(i);
        }

        return n;
    }




    public static void main(String[] args) {
        int[] nums = {3, 2, 4};
        int target = 6;
        System.out.println(Arrays.toString(twosun(nums, target))); // [1, 2]
    }
}
