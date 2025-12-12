
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List,sarth.Book" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Students</title>
<style>
body{
background-image:url("a.jpg");}
table {
    width: 80%;
    margin: auto;
    border-collapse: collapse;
    box-shadow: 0 8px 10px grey;
}
th, td {
    border: 1px solid #333;
    padding: 8px;
    text-align: center;
}
th { background: radial-gradient(circle,beige,grey);}
h1 {
    text-align: center;
    color: darkblue;
}

</style>
</head>
<body>
<h1>All Students</h1>
<%
    List<Book> s1 = (List<Book>) request.getAttribute("Booklist");
    if (s1 != null && !s1.isEmpty()) {
%>
<table>
<thead>
<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Email</th>
    <th>Course</th>
    <th>Gender</th>
</tr></thead>
<%
    for (Book b : s1) {
%>
<tr>
    <td><%=b.getId() %></td>
               <td><%=b.getBname() %></td>
               <td><%=b.getAname() %></td>
               <td><%=b.getGenre()%></td>
               <td><%=b.getPrice() %></td>
</tr>
<%
    }
%>
</table>
<%
    } else {
%>
<h3 style="text-align:center; color:red;">No students found!</h3>
<%
    }
%>
</body>
</html>