<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
  <head>
    <title>Success</title>
  </head>
  <body>
    <h2>Leave Application Submitted Successfully!</h2>
    <p>Your leave request has been recorded.</p>
    <a href="<%= request.getContextPath() %>/home/services.jsp"
      >Submit another application</a
    >
  </body>
</html>
