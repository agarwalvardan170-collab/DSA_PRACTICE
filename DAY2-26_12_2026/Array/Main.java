public class Main {
  //////////////// 1 - SUM OF ARRAY ELEMENTS ////////////
  // void main(){
  //   int n = 5;
  //   int [] arr = {1,2,3,4,5};
  //   int sum =0;
  //   for(int i=0;i<arr.length;i++){
  //    sum+=arr[i];
  //   }
  //   System.out.println(sum);

  // }

  ///////////////// 2 - COUNT OF ODD NUMBER IN ARRAY ////////
//   void main(){
//     int [] arr = {1,2,3,4,5};
//     int cnt =0;
//     for(int i =0;i<arr.length;i++){
//      if(arr[i]%2!=0){
//       cnt++;
//      }
//     }
//     System.out.println(cnt);
//   }
// }

// ///////////////// 3 - Check if the Array is Sorted /////////
// void main(){
//   int [] arr = {1,2,3,4,5};
//   boolean flag = true;
//   for(int i=1;i<arr.length;i++){
//     if(arr[i-1]>arr[i]){
//        flag =false;
//        break;
//     }
//   }
//   System.out.println((flag==true ? "True" : "False"));
// }

///////////////////// 4 - Reverse an array /////////////
// void main(){
//   int [] arr = {1,2,1,1,5,1};
//   int i =0;
//   int j =arr.length-1;
//   while(i<=j){
//      int temp = arr[i];
//      arr[i] = arr[j];
//      arr[j] = temp;
//      i++;
//      j--;
//   }
//   for(int val:arr){
//     System.out.print(val);
//   }
// }

// ///////////////////// 5 - Linear Search /////////////////
// void main(){
//   int [] nums = {2,3,4,5,3};
//   int target = 3;
//  int ans =-1;
//   for(int i=0;i<nums.length;i++){
//     if(nums[i]==target){
//        ans =i;
//       break;
//     }
//   }
//    System.out.println(ans);
// }

//////////////////// 6 - Largest Element ////////////


// void main(){

//   ////////////////// Method -1 -> With max of Math method /////////
//   // int [] nums = {3, 3, 6, 1};
//   // int ans = nums[0];
//   // for(int i :nums){
//   //   ans = Math.max(ans,i);
//   // }
//   // System.out.println(ans);

//   //////////////// Method -2 -> without max of Math method /////////
// //    int [] nums = {3, 3, 6, 1};
// //   int ans = nums[0];
// //   for(int i = 0;i<nums.length;i++){
// //     if(ans<nums[i]){
// //      ans  = nums[i];
// //     }
// //   }
// //   System.out.println(ans);

// }



}
