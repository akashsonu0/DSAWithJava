package pwskills.com;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class heapPractise {
	public static void main(String[] args) {
		int[] arr = {6,5,3,2,8,10,9};
		int k = 3;
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
		List<Integer> ans = new ArrayList<Integer>();
		for(int ele : arr) {
			pq.add(ele);
			if(pq.size() > k) ans.add(pq.remove());
		}
		while(pq.size()>0) {
			ans.add(pq.remove());
		}
		System.out.println(ans);
	}
}
