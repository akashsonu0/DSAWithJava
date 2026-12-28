package DP_Practise;

import java.util.Arrays;
import java.util.Scanner;

/*
  *  You are given a number 'n'. Denoting that there are 'n' 
  *  friends. Find out the no. of ways in which a person can 
  *  either pair up or stay single.
  */

public class FriendsPairingProblem01 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] dp = new int[n+1];
		Arrays.fill(dp,-1);
		System.out.println(pair(n,dp));
	}

	private static int pair(int n,int[] dp) {
		if(n <= 2) return n;
		if(dp[n] != -1) return dp[n];
		return dp[n] = pair(n-1,dp) + (n-1)*pair(n-2,dp);
	}

}
