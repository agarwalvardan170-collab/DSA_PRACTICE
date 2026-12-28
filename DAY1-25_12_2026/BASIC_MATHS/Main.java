/////////////  Count all Digits of a Number ///////
// import java.util.Scanner;
// void main(){
//   Scanner sc = new Scanner(System.in);
//   int digits = sc.nextInt();
//   int cnt =0;
//   while(digits>0){
//     int digit = digits%10;
//     cnt++;
//     digits /=10 ;
//   }
//   System.out.println(cnt);
// }

/////// Count number of odd digits in a number //////
// import java.util.Scanner;
// void main(){
//     Scanner sc = new Scanner(System.in);
//     int digits  = sc.nextInt();
//     int cnt =0;
  
//     while(digits>0){
//        int digit = digits%10;
//        if(digit%2!=0){
//          cnt++;
//        }
//        digits/=10;
//     }
//     System.out.println(cnt);
// }

///////////////// Reverse Integer ///////////////
// void main(){
//   int x =234;
//     int cnt =0;
//         boolean flag =false;
//         if(x<0){
//             x=-(x);
//             flag = true;
//         }
   
//        int rev =0;
//         while(x>0){
//             int digit = x%10;
//               if (rev > Integer.MAX_VALUE / 10 ||
//                (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
//              System.out.println(0);
//        }

//       if (rev < Integer.MIN_VALUE / 10 ||
//     (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
//      System.out.println(0);
//      }
//             rev =  rev*10+digit;
//             x/=10;
//         }
           
//         if(flag){
//             System.out.println((int)(-rev));
//         }
//         else{
//             System.out.println((int)(rev));
//         }
        
//     }

/////////////////////// Pailindrom////////////
// void main(){
//   int x =121;
//         int rev = 0;
//         int digits = x;
//         if(digits<0){
//             System.out.println(false);
//         }
//         while(digits>0){
//             int digit  = digits%10;
//             if(rev> Integer.MAX_VALUE/10 || rev==Integer.MIN_VALUE/10){
//                  System.out.println(false);
//             }
//             rev = rev*10+digit;
//             digits/=10;
//         }
//         if(rev==x){
//              System.out.println(true);
//         }
//         else{
//              System.out.println(false);
//         }
//     }

////////////////// 957. Return the Largest Digit in a Number //////////////////
// import java.util.Scanner;
// void main(){
//   Scanner sc  = new Scanner(System.in);
//   int n= sc.nextInt();
//   int ans = 0;
//   while(n>0){
//     int digit = n%10;
//     ans = Math.max(ans,digit);
//     n/=10;
//   }
//   System.out.println(ans);
// }

////////////////// Factorial of a given number ////////////
// import java.util.Scanner;
// void main(){
//   Scanner sc  = new Scanner(System.in);
//   int n= sc.nextInt();
//  if(n==0|| n==1){
//         System.out.println(1);
//      }
//      int ans = 1;
//      for(int i=n;i>0;i--){
//         ans*=i;
//      }
//     System.out.println(ans);
//     }

  ////////////////////////// Armstrong Number ///////////

//  import java.util.Scanner;
// void main(){
//   Scanner sc  = new Scanner(System.in);
//   int n= sc.nextInt();
//     int rev = 0;
//     int digit = n;
//     if(digit<0){
//         digit = -(digit);
//     }
//     int length =0;
//     int digit_length= digit;
//     while(digit_length>0){
//         int number = digit_length%10;
//         length++;
//         digit_length/=10;
//     }
//     while(digit>0){
//     int number = digit%10;
//     rev +=Math.pow(number,length);
//     digit/=10;

//     }
//     if(n==rev){
//         System.out.println(true);
//     }
//     else{
//          System.out.println(false);
//     }
//     }

 ////////////////////// Perfect  Number ////////////////
// import java.util.Scanner;
// void main(){
//   Scanner sc  = new Scanner(System.in);
//   int num = sc.nextInt();
//         int ans = 0;
//         for(int i =1;i<num;i++){
//             if(num%i==0){
//                 ans+=i;
//             }
//         }
//         if(num==ans){
//           System.out.println(true);
//         }
//         else{
//            System.out.println(false);
//         }
//     }   

////////////////////// Check for Prime Number //////////
// import java.util.Scanner;
// void main(){
//   Scanner sc = new Scanner(System.in);
//   int number = sc.nextInt();
//   if(number<=1){
//      System.out.println(true);
//   }

//   for(int i=2;i<number;i++){
//     if(number%i==0){
//        System.out.println(false);
//     }
//   }
//   System.out.println(true);
// }


/////////////////// GCD OF TWO NUMBERS ///////////
// APPROACH - GCD(A,B) = GCD(B,A%B);
// void main(){
//   int a= 1;
//   int b =2;
//   while(b!=0){
//     int temp = b;
//     b = a%b;
//     a = temp; 
//   }
//   System.out.print(a);
// }

////////////////// LCM of two numbers ////////////
// Approach - LCM(A,B) = A*B/GCD(A,B);
// void main(){
//   int a= 12;
//   int b =18;
//   int c = a*b;
//   while(b!=0){
//      int temp = b;
//       b = a%b;
//       a = temp; 
//   }
//  System.out.println(c/a);
// }