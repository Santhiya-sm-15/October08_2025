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