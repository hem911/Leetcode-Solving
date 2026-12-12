class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0; 
        int ten = 0;
        int twenty = 0;
        int count =0 ;
        for(int i = 0 ; i < bills.length; i++){
            if(bills[i]==5){
                five++;
                count++;
            }
            else if(bills[i]==10){
                
                if(five == 0){
                    return false;
                }
                else {
                    five--;
                    count++;
                    ten++;
                }
            }
            else if(bills[i] == 20){
                if(ten != 0 && five != 0){
                    ten --;
                    five --;
                }
                else if (five >= 3) {
                    five = five - 3;
                }
                else {
                    return false ; 
                }
            }

        }
        
        return true;
        
    }
}