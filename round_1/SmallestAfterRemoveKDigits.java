// after removing the k number of digits,, we will return the smallest number.
// Simple logic. eighter to get largest or smallest after k digits removal.. 

// Remove From LEFT SIDE , as it weights the more value in the digits we have

public String removeKdigits(String num, int k) {
  
   // Edge case: if we need to remove all digits
    if (num.length() == 0) {
        return "0";
      }

      Stack<Character> stack = new Stack<>();

        // Step 1: Process each digit
        for (char digit : num.toCharArray()) {
            // Remove larger digits from stack when we find smaller digit
            // 1. Ensure stack is not empty
            // 2. Ensure K still has capacity to process the digits
            // 3. Ensure the current digit is greater than incoming digit.. then store the smaller digit
                  // by deleting the current greater digit..     ( vice versa for the greater digit)
            while (!stack.isEmpty() && k > 0 && stack.peek() > digit) {
                stack.pop();
                k--;
            }
            stack.push(digit);
        }

          // Step 4: If k is still > 0, remove digits from the end
          // This happens if number is 12345 -> this already in smallest number combo from left side
          // This happens if number is 54321 ( largest digit) -> this already in largest number combo from right side
          // So now at any way remove the number of digits from right side to make the smallest or largest number
        while (k > 0) {
            stack.pop();
            k--;
        }

        // Now grab all the numbers from stack and convert into string and send
        // Step 5: Construct the string from the stack
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
        }
        sb.reverse(); // Stack pops in reverse order

        
        // Remove leading zeros
        while (sb.length() > 1 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }
        
        return sb.length() == 0 ? "0" : sb.toString();  
}
