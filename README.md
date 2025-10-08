# October08_2025
The problem that i solved today in leetcode

You are given two positive integer arrays spells and potions, of length n and m respectively, where spells[i] represents the strength of the ith spell and potions[j] represents the strength of the jth potion.

You are also given an integer success. A spell and potion pair is considered successful if the product of their strengths is at least success.

Return an integer array pairs of length n where pairs[i] is the number of potions that will form a successful pair with the ith spell.

Code:
class Solution {
    public int check(int[] arr,int x,long target)
    {
        int i=0,j=arr.length-1;
        int ans=-1;
        while(i<=j)
        {
            int mid=(i+j)/2;
            if((long)arr[mid]*(long)x>=target)
            {
                ans=mid;
                j=mid-1;
            }
            else
                i=mid+1;
        }
        return ans;
    }
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n=spells.length;
        int m=potions.length;
        int[] res=new int[n];
        Arrays.sort(potions);
        for(int i=0;i<n;i++)
        {
            int x=check(potions,spells[i],success);
            if(x!=-1)
                res[i]=m-x;
        }
        return res;
    }
}
