package ru.S1lvestr.Lab3.Lab32;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import ru.S1lvestr.Lab2.Interface.Sorting;

public class RadixSort implements Sorting<BigInteger> {
    static BigInteger getMax(List<BigInteger> nums) {
        BigInteger result = nums.getFirst();
        for (int i = 1; i < nums.size(); i++) {
            if (result.compareTo(nums.get(i)) < 0) {
                result = nums.get(i);
            }
        }
        return result;
    }

    static void countingSort(List<BigInteger> nums, BigInteger exp) {
        int n = nums.size();
        if (n == 0) return;
        List<BigInteger> temp = new ArrayList<>(nums);
        int[] countArray = new int[10];
        for (int i = 0; i < 10; i++) {
            countArray[i] = 0;
        }
        for (int i = 0; i < n; i++) {
            int index = nums.get(i).divide(exp).remainder(BigInteger.TEN).intValue();
            countArray[index]++;
        }
        for (int i = 1; i < 10; i++) {
            countArray[i] += countArray[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            int index = temp.get(i).divide(exp).remainder(BigInteger.TEN).intValue();
            nums.set(countArray[index] - 1, temp.get(i));
            countArray[index]--;
        }
    }

    @Override
    public void sort(List<BigInteger> nums) {
        if (nums.isEmpty()) return;
        BigInteger max = getMax(nums);
        for (BigInteger exp = BigInteger.ONE;
             max.divide(exp).compareTo(BigInteger.ZERO) > 0;
             exp = exp.multiply(BigInteger.TEN)
        ) {
            countingSort(nums, exp);
        }
    }
}
