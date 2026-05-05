package Search;

public class BinarySearch {

    public static int binarySearch(int [] nums, int target){
        int left=0;
        int right= nums.length-1;
        while(left<=right){
            int mid= left+(right-left)/2;
            if (nums[mid] == target){
                return mid;
            }
            else if(nums[mid]>target){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int [] nums= {1,4,5,7,10,13};
        int target= 10;
        int result= binarySearch(nums,target);
        if (result!=-1){
            System.out.println(target+" is at the position "+(result+1));
        }
        else
            System.out.println("Element not found in the array");
    }
}
 