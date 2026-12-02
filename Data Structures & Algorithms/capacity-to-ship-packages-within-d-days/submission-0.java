class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min=0;
        int max=0;
        for(int w : weights){
            min=Math.max(min,w);
            max+=w;
        }
        while(min<max){
            int mid=min+(max-min)/2;
            if(feasible(weights,days,mid)){
                max=mid;
            }
            else{
                min=mid+1;
            }
        }
        return min;
        
    }
    public boolean feasible(int[] weights, int days, int capacity){
        int totalWeight=0;
        int d=1;
        for(int w: weights){
            totalWeight+=w;
            if(totalWeight>capacity){
                d++;
                totalWeight=w;
            }
            if(d>days){
                return false;
            }
            
        }
        return true;  
    }
}