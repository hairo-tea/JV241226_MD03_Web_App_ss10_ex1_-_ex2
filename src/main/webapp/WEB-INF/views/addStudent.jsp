<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thêm Mới Sinh Viên</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        h2 {
            color: #333;
            text-align: center;
            margin-bottom: 20px;
        }
        form {
            width: 500px;
            margin: 0 auto;
            background: #ffffff;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
        }
        div {
            margin-bottom: 25px;
        }
        label {
            display: block;
            font-weight: bold;
            margin-bottom: 8px;
            color: #555;
        }
        .form-control {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
            font-size: 14px;
        }
        input[type="radio"] {
            width: auto;
            margin-right: 5px;
            display: inline-block;
        }
        input[type="submit"] {
            background-color: #007bff;
            color: white;
            border: none;
            padding: 12px 15px;
            border-radius: 5px;
            cursor: pointer;
            width: 100%;
        }

        .error {
            color: red;
            font-size: 0.9em;
            margin-top: 5px;
        }
    </style>
</head>
<body>
<h2>Thêm Mới Học Sinh</h2>
<form:form modelAttribute="student"  method="post">
    <div>
        <form:label path="studentName">Tên Sinh Viên:</form:label>
        <form:input path="studentName" cssClass="form-control"/>
        <form:errors path="studentName" cssClass="error"/>
    </div>
    <div>
        <form:label path="email">Email:</form:label>
        <form:input path="email" cssClass="form-control"/>
        <form:errors path="email" cssClass="error"/>
    </div>
    <div>
        <form:label path="ageMark">Điểm Số:</form:label>
        <form:input path="ageMark" type="number" step="0.01" cssClass="form-control"/>
        <form:errors path="ageMark" cssClass="error"/>
    </div>
    <div>
        <form:label path="isStudying">Tình Trạng:</form:label>
        <div>
            <form:radiobutton path="isStudying" checked="checked" value="true"/> Đang Học
            <form:radiobutton path="isStudying" value="false"/> Đã Nghỉ
        </div>
    </div>
    <div>
        <input type="submit" value="Thêm"/>
    </div>

</form:form>
</body>
</html>