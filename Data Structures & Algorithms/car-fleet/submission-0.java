class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
      int n = position.length;
      double car[][] = new double[n][2];//position,speed
      for(int i = 0;i<n;i++){
        car[i][0] = position[i];
        car[i][1] = (double)(target-position[i])/speed[i];
      }
      Arrays.sort(car,(a,b)->Double.compare(b[0],a[0]));
      double slowest = 0;
      int fleets = 0;
      for(int i = 0;i<n;i++){
        double curr = car[i][1];
        if(curr>slowest){
            fleets+=1;
            slowest = curr;
        }
      }
      return fleets;
    }
}
