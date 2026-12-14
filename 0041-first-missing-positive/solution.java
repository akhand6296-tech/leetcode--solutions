class Solution {
    public int firstMissingPositive(int[] arr) {
        int num = arr.length;
        for(int i = 0; i<= num -1;i++){
             while(arr[i]>0 &&  arr[i]<= num && arr[i]!= arr[arr[i]-1]){
                int temp = arr[i];
                arr[i] = arr[temp - 1];
                arr[temp - 1] = temp;
             }
}
        for(int i = 0; i < num; i++){
            if(arr[i] != i+1){
                return i+1;
                
            }
        }
        return num +1;
    }
}

