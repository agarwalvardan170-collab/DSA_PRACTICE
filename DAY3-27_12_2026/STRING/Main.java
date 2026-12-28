public class Main {
  /////////// Leetcode -344 Reverse string /////////
  // void main() {
  //     String [] big = {"b","i","g"};
  //     int i =0;
  //     int j = big.length-1;
  //     while(i<=j){
  //       String temp = big[i];
  //       big[i] = big[j];
  //       big[j] = temp;
  //       i++;
  //       j--;
  //     }
  //     for(String val:big){
  //      System.out.println(val);
  //     }
  // }

// /////////// Leetcode -> 125. Valid Palindrome ///////
// void main(){
//   String s = "A man, a plan, a canal: Panama";
//    s = s.toLowerCase();
//   s = s.replaceAll("[^a-z0-9]", "");
//    int j =s.length()-1; 
//    int i = 0;
//    boolean flag  = true;
//    while(i<=j){
//     if(s.charAt(i)!=s.charAt(j)){
//       flag= false;
//       break;
//     }
//     i++;
//     j--;
//    }
//    System.out.println((flag==true) ? true : false);
// }


 // Leetcode -> 1903. Largest Odd Number in String
// void main(){
//   String s = "02345";
//   String s1 ="";
//  if(s.charAt(0)==0){
//     s1 = s.substring(1,s.length());
//   }
//         for(int i =s1.length()-1;i>=0;i--){
//     if((s1.charAt(i)-'0')%2 !=0){
//        return s1.substring(0,i+1);
//     }
//   }
//    return s1;
// }

//////// leetcode ->  14. Longest Common Prefix
// void main(){
//    String [] strs = {"flower","flow","ght"};
//    String ans = strs[0];
//    for(int i=1;i<=strs.length-1;i++){
//     String c ="";
//     for(int j =0;j<Math.min(ans.length(),strs[i].length());j++){
//       if(ans.charAt(j)==strs[i].charAt(j)){
//         c+=strs[i].charAt(j);
//       } 
//       else{
//         break;
//       }
//     }
//     ans = c;
//    }
//  System.out.println(ans);
// }
}