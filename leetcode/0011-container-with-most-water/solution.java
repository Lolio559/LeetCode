class Solution {
    public int maxArea(int[] height) {
        int max=0;
	      int i=0;
	      int j=height.length-1;
	      
	      while(i!=j) {
	    	  if(height[i]<=height[j]) {
	    		  if((Math.abs(i-j)*height[i])>max) {
	    			  max=(Math.abs(i-j)*height[i]);
	    		  }
	    		  i++;
	    	  }
	    		  else if(height[j]<=height[i]) {
	    			  if(height[j]<height[i]) {
	    	    		  if((Math.abs(i-j)*height[j])>max) {
	    	    			  max=(Math.abs(i-j)*height[j]);
	    	    		  }
	    	    		  j--;
	    	    	  }
	    		  }else{i++;}
	      }
		  return max;
    }
}
