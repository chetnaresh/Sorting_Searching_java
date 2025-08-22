public class LinearSearch {
    public static int linear_search(int [] arr,int target){
        for (int i=0;i<arr.length;i++){
            if (arr[i]==target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String [] args){
        int [] arr={10,20,30,40,50};
        int target=30;
        int res=linear_search(arr,target);
        if (res==-1){
            System.out.println("Not found");
        }
        else{
            System.out.println("Found"+res);
        }
    }
}
