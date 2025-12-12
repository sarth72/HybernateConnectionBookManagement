<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,sarth.Book"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

	<%
List<Book> sarthBook=(List<Book>)request.getAttribute("Booklist");
%>

	<table>
		<thead>
			<tr>
				<th>id</th>
				<th>name</th>
				<th>Auhor</th>
				<th>Genre</th>
				<th>Price</th>

			</tr>


		</thead>
		<%for(Book b :sarthBook){%>
		<tbody>
			<tr>
               <td><%=b.getId() %></td>
               <td><%=b.getBname() %></td>
               <td><%=b.getAname() %></td>
               <td><%=b.getGenre()%></td>
               <td><%=b.getPrice() %></td>
               
			</tr>
		</tbody>

	</table>

</body>
</html>