// TODO: Auto-generated Javadoc
public class ExpressionEvaluator {
	// These are the required error strings for that MUST be returned on the appropriate error 
	// for the JUnit tests to pass

	private static final String PAREN_ERROR = "Paren Error: ";
	private static final String OP_ERROR = "Op Error: ";
	private static final String DATA_ERROR = "Data Error: ";
	private static final String DIV0_ERROR = "Div0 Error: ";
	private static final int isDouble = 0;
	private static final int isOperator =  1;
	private static final int isError = 12;



	// The placeholders for the two stacks

	private GenericStack<Double> dataStack;
	private GenericStack<String>  operStack;
	private String[]data = null;
	private String  token;
	private double multiplier = 1;
	private String prevToken = "";
	private boolean nextValue = false;
	



	/**
	 * Convert to tokens. Takes a string and splits it into tokens that
	 * are either operators or data. This is where you should convert 
	 * implicit multiplication to explict multiplication. It is also a candidate
	 * for recognizing negative numbers, and then including that negative sign
	 * as part of the appropriate data token.
	 *
	 * @param str the str
	 * @return the string[]
	 */
	private String[] convertToTokens(String str) {
		str = padString(str);
		String[]s = str.split("\\s+");
		return s;
	}
	private boolean isHigherPrecidence(String s1, String s2) {
		if(s2.equals("")) {
			return false;
		}
		if(s1.equals(s2)) {
			return true;
		}
		if(s1.equals("(")) {
			return true;
		}
		if(s2.equals("(")) {
			return false;
		}		
		if(s1.equals("*") || s1.equals("/")){
			return true;
		}
		if(s2.equals("*") || s2.equals("/")) {
			return false;
		}
		if(s1.equals("+") || s1.equals("-")) {
			return true;
		}
		if(s2.equals("+") || s2.equals("-") ) {
			return false;
		}

		return false;

	}
	private String padString(String in) {
		//TODO: Implement this method - it should be no more than 2-3 lines
		String g =  in.replaceAll("([\\Q-+*/()\\E])", " $1 " );
		return g.replaceAll("^[\\s]*", "");
	}
	private int identifyTokenType(String in) {
		//TODO: Implement this method...
		String rx = "[\\Q+-/*()\\E]";
		String paddedInput = padString(in);
		String[] tokens = paddedInput.split("\\s+");
		for(int i = 0; i < tokens.length; i++) {
			if(tokens[i].matches("^[0-9]+$")) {
				return isDouble;
			}

			if(tokens[i].matches("^[0-9]+[\\.]+[0-9]+$")) {
				return isDouble;
			}

			else if(tokens[i].matches("^[\\Q+-*/()\\E]+$")) {
				return isOperator;

			}
			else {
				return isError;
			}
		} 
		return isError;
	}

	/**
	 * Evaluate expression. This is it, the big Kahuna....
	 * It is going to be called by the GUI (or the JUnit tester),
	 * and:
	 * a) convert the string to tokens
	 * b) if conversion successful, perform static error checking
	 *    - Paren Errors
	 *    - Op Errors 
	 *    - Data Errors
	 *     
	 * c) if static error checking is successful:
	 *    - evaluate the expression, catching any runtime errors.
	 *      For the purpose of this project0, the only runtime errors are 
	 *      divide-by-0 errors.


	 * @param str the str
	 * @return the string
	 */


	private double  doEquation(double value1, double value2, String operator) {
		double result = 0;
		if(operator.equals("+")) {
			result = value1 + value2;
		}
		if(operator.equals("*")) {
			result = value1* value2;
		}
		if(operator.equals("-")) {
			result = value2 - value1;
		}
		if(operator.equals("/")) {

			result = value2 / value1;
		}
		return result;
	}

	private void  TOSOperation(String token) {
		double value1 = 0;
		double value2 = 0;
		String operation = "";
		if (!token.equals(")")) {
			value1 = dataStack.pop();
			value2 = dataStack.pop();
			operation = operStack.pop();
			if(value1 == 0) {
				checkForErrors(value2 + operation + value1);
			}
			
			dataStack.push(doEquation(value1,value2,operation));
		}
		else {
			while(!operStack.peek().equals("(")) {
				value1 = dataStack.pop();
				value2 = dataStack.pop();
				operation = operStack.pop();
				if(value1 == 0) {
					checkForErrors(value2 + operation + value1);

				}
				dataStack.push(doEquation(value1,value2,operation));
			}
			multiplier = dataStack.peek();

			operStack.pop();
			return;

		}
	}
	private String checkForErrors(String str) {
		data = convertToTokens(str);
		int leftCount = 0;
		int rightCount = 0;
		for(int x = 0; x < data.length; x++) {
			String oppCheck = checkForOpperatorErrors(str);
			String dataCheck = checkForDataErrors(str); 
			if(data[x].equals("(")){
				leftCount++;
			}
			if(data[x].equals(")")) {
				rightCount++;
			}
			if(x+1 < str.length() && data[x].equals("(") && data[x+1].equals(")")) {
				return PAREN_ERROR + "nothing inside parenteses";
			}
			else if(x< str.length()-1 && data[x].equals("/") && data[x+1].equals("0")) {
				System.out.print("Fails on dividing by 0");
				return DIV0_ERROR + "cannot divide by 0";
			}
			if(!oppCheck.equals("")) {
				return OP_ERROR + oppCheck;
			}
			if(!dataCheck.equals("")) {
				return DATA_ERROR + dataCheck;
			}
		}
		if(leftCount != rightCount) {
			return "Paren Error: not all parenteses have a much";
		}
		return "";
	}


	
	
	private String checkForOpperatorErrors(String str) {
		data = convertToTokens(str);
		for(int x = 0; x < data.length; x++) {
			if(x!= data.length-1 && identifyTokenType(data[x]) == isOperator 
					&& identifyTokenType(data[x+1]) == isOperator && !data[x+1].equals("-") 
					&& !data[x+1].equals("(") && !data[x].equals( ")")) {
				System.out.print("Fails on operators");
				return "invalid alignment of operaotrs";
			}

			else if(identifyTokenType(data[0]) == isOperator && !data[0].equals("(") && !data[0].equals(")") && !data[0].equals("-")) {
				System.out.print("Opp Error");
				return "cannot begin with such operator";
			}
			else if( data.length > 1&&identifyTokenType(data[data.length-1]) == isOperator && !data[data.length-1].equals(")")) {
				System.out.print("Opp Error");
				return "cannot end with such operator";
			}
			if(x < data.length-2 && identifyTokenType(data[x]) == isOperator && identifyTokenType(data[x+1]) == isOperator 
					&& identifyTokenType(data[x+2]) == isOperator && !data[x+2].equals("(") && !data[x+2].equals(")") && !(data[x+2].equals("-") && data[x+1].equals("("))) {
				System.out.print("Opp Error");

				return "invalid allignment of operators";
			}
		}
		return "";
	}
	private String checkForDataErrors(String str) {
		data = convertToTokens(str);
		for(int x = 0; x < data.length; x++) {
			if(x!= data.length-1 && identifyTokenType(data[x]) == isDouble
					&& identifyTokenType(data[x+1]) == isDouble) {
				System.out.print("Data Error:");
				return "numbers are not seperated by operator";
			}
			else if( identifyTokenType(data[x]) == isError) {
				System.out.print("Data Error:");
				return "invalid value";
			}
		}
		return "";
	}
	public void NegativeNumbers(int x) {
		if(!operStack.empty() && data[x-1].equals("-")) {
			operStack.pop();
			operStack.push("-");
		}
		else {
			nextValue = true;
			if(x == 0 || data[x-1].equals("(")){
				return;
			}
			if(!operStack.empty() && operStack.peek().equals("(")) {
				operStack.push("+");
			}
			else if(x != 0 && (data[x-1].equals("*") || data[x-1].equals("/") || data[x-1].equals("+"))) {
				prevToken = data[x-1];
			}
			else if(!operStack.empty() && isHigherPrecidence(operStack.peek(), token)) {
				dataStack.push(doEquation(dataStack.pop(), dataStack.pop(), operStack.pop()));
				operStack.push("+");
			}	
			else if((operStack.empty() &&  x != 0)) {
				operStack.push("+");
			}
			else if(x!= 0 && identifyTokenType(data[x-1]) != isOperator ) {
				operStack.push("+");
			}
			}
		}
	
			
		
	
	

	protected String evaluateExpression(String str) {
		multiplier = 1;
		if(checkForErrors(str) == "") {
			dataStack =  new GenericStack<Double>();
			operStack =  new GenericStack<String>();
			data = convertToTokens(str);
			String result = "";
			prevToken = "";
			System.out.print(data[0]);
			for(int x = 0; x < data.length;x++) {
				if(!operStack.empty() && !dataStack.empty() && dataStack.peek() == 0 && operStack.peek().equals("/")) {
					return "Div0 Error:";
				}
				result = result + data[x] + " ";
				token = data[x];
				if(identifyTokenType(token) == isDouble) {
					evaluateNumbers();
				}
				else if(identifyTokenType(token) == isOperator) {
					evaluateOperators(x);
				}
			}
			while(!operStack.empty()) {
				if(!operStack.empty() && !dataStack.empty() && dataStack.peek() == 0 && operStack.peek().equals("/")) {
					return "Div0 Error:";
				}
				dataStack.push(doEquation(dataStack.pop(), dataStack.pop(), operStack.pop()));
			}
			return result + " = " +  dataStack.pop();
		}
		return checkForErrors(str);
	}
	public void evaluateOperators(int x) {
		multiplier = 1;
		if(token.equals("(") && x!= 0  && (data[x-1].equals(")") || identifyTokenType(data[x-1]) != isOperator)) {
			operStack.push("*");
		}
		if(token.equals(")")) { 

			TOSOperation(token);
		}
		else if(token.equals("-")) {
			NegativeNumbers(x);
		}
		else if(operStack.empty()) {
			operStack.push(token);
		}
		else if(operStack.peek().equals("(")) {
			operStack.push(token);
		}
		else if(isHigherPrecidence(operStack.peek(), token)) {
			TOSOperation(token);
			operStack.push(token);
		}
		else if(!isHigherPrecidence(operStack.peek(), token)) {
			operStack.push(token);
		}
	}
	private void evaluateNumbers() {
		if(nextValue == true) {
			dataStack.push(Double.parseDouble(token) - 2*(Double.parseDouble(token)));
			nextValue = false;
			if(!operStack.empty() && isHigherPrecidence(operStack.peek(), prevToken)) {
				dataStack.push(doEquation(dataStack.pop(), dataStack.pop(), operStack.pop()));
			}
		}
		else {
			dataStack.push(Double.parseDouble(token) * multiplier);
		}
	}
}
