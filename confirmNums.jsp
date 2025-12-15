

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s" %>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Confirm Lotto Numbers</title>
    </head>
    <body>
        <h1>Welcome, <s:property value="playerName" /> </h1>
		
		Your chosen lotto numbers are :
		<s:property value="num1" /> 
		<s:property value="num2" /> 
		<s:property value="num3" /> 
		<s:property value="num4" /> 
		</br>
		<s:form action="playAgain" >
            Would you like to play again, answer yes or no <s:textfield name="playAgainAnswer" /> </br>
					
            <s:submit />
        </s:form>
		
    </body>
</html>
