<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="UploadPDF" method="post" enctype="multipart/form-data">
<label>Select pdf:</label>
<input type="file" name="pdf" accept=".pdf" required>
<input type="submit" value="upload pdf">

</form>
</body>
</html>