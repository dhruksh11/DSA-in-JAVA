class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
     int total = numBottles;
     int empty = numBottles;

     while(empty>=numExchange){
        int newBottles = empty/numExchange;
         total += newBottles;
         empty = (empty%numExchange)+newBottles;
     }
      return total;
      // one line solution
      //return numBottles + (numBottles - 1)/(numExchange - 1);
    }
}