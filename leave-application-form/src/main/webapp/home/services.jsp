<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Leave Application Form</title>
  </head>
  <body>
    <h2>Leave Application Form</h2>

    <form action="<%= request.getContextPath() %>/submitLeave" method="post">
      <label for="employeeName">Employee Name:</label>
      <input
        type="text"
        id="employeeName"
        name="employeeName"
        required
      /><br /><br />

      <label for="leaveType">Leave Type:</label>
      <select id="leaveType" name="leaveType" required>
        <option value="Sick Leave">Sick Leave</option>
        <option value="Casual Leave">Casual Leave</option>
        <option value="Annual Leave">Annual Leave</option></select
      ><br /><br />

      <label for="fromDate">From Date:</label>
      <input type="date" id="fromDate" name="fromDate" required /><br /><br />

      <label for="toDate">To Date:</label>
      <input type="date" id="toDate" name="toDate" required /><br /><br />

      <label for="reason">Reason:</label><br />
      <textarea id="reason" name="reason" rows="4" cols="40" required></textarea
      ><br /><br />

      <button type="submit">Submit Leave Application</button>
    </form>
  </body>
</html>
