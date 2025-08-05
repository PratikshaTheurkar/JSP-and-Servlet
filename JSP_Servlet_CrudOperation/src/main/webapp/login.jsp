<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<!-- create login page Structure using jsp page -->
<body>
 <form action="saveServlet"><!-- connect Servlet Page -->
 	Roll Number <input Type="text" name="roll"><br><br>
 	UserName <input Type="text" name="name"><br><br>
 	 Password <input Type="text" name="pass"><br><br>
 	 <input Type="submit" value="submit">
 </form>
</body>
</html>