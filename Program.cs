using System;

 class Program
{
    static void Main(){
    string[] arr = {"apple","mango","watermelon","banana","orange"};
    int longestLength = 0;
    foreach (string str in arr){
        if(str.Length > longestLength){
            longestLength = str.Length;
        }    
    }
    Console.WriteLine("The Length of the Longest string is :" + longestLength);
}
}