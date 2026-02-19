# Leave Management System (Servlet + JSP)

A simple Java web application for leave management built using Servlet, JSP, and Maven.

## Features

- Login page with fixed admin credentials
- Leave application form page
- Success page after form submission
- Maven-based build (`.war` packaging)

## Default Login

- Username: `admin`
- Password: `admin123`

## Project Structure

```text
leave-application-form/
├── pom.xml
└── src/main/
	├── java/com/example/util/LeaveApplicationForm.java
	└── webapp/
		├── index.jsp
		├── success.jsp
		├── home/services.jsp
		└── WEB-INF/web.xml
```

## Tech Stack

- Java Servlet API (`javax.servlet`)
- JSP
- Maven
- Apache Tomcat 9 (recommended) or Jetty 9 plugin

## Prerequisites

- Java JDK 8+ (JDK 17 works)
- Maven 3.8+
- (Optional) Apache Tomcat 9 for external deployment

## Build the Project

From workspace root:

```powershell
mvn -f "e:\Siddesh_Internship\Assignment-7\leave-application-form\pom.xml" clean package
```

Or from project folder:

```powershell
cd "e:\Siddesh_Internship\Assignment-7\leave-application-form"
mvn clean package
```

Generated WAR:

```text
leave-application-form/target/leave-application-form.war
```

## Run with Maven Jetty

From project folder:

```powershell
cd "e:\Siddesh_Internship\Assignment-7\leave-application-form"
mvn jetty:run "-Djetty.http.port=8080"
```

If PowerShell parses `-D` incorrectly, use:

```powershell
mvn --% jetty:run -Djetty.http.port=8080
or
`mvn jetty:run "-Djetty.http.port=8080"`

```

App URL:

```text
http://localhost:8080/
```

## Run on Apache Tomcat 9

1. Build WAR:

```powershell
cd "e:\Siddesh_Internship\Assignment-7\leave-application-form"
mvn clean package
```

2. Copy WAR to Tomcat:

```text
<TOMCAT_HOME>/webapps/leave-application-form.war
```

3. Start Tomcat:

```powershell
<TOMCAT_HOME>\bin\startup.bat
```

4. Open:

```text
http://localhost:8080/leave-application-form/
```

## Application Flow

1. Open app root
2. Login with admin credentials
3. Fill leave form and submit
4. Redirect to success page

## Troubleshooting

### 1) PowerShell error: `Unexpected token 'jetty:run'`

Cause: Running `pom.xml` like a command.

Fix:

```powershell
mvn -f "e:\Siddesh_Internship\Assignment-7\leave-application-form\pom.xml" jetty:run "-Djetty.http.port=8080"
```

### 2) Port already in use

Use another port:

```powershell
mvn --% jetty:run -Djetty.http.port=10080
```

### 3) Tomcat JSP error: `ClassNotFoundException: org.apache.jsp.index_jsp`

Usually caused by stale Tomcat cache or incomplete redeploy.

Fix steps:

1. Stop Tomcat
2. Delete:
   - `<TOMCAT_HOME>/work/Catalina/localhost/leave-application-form`
   - `<TOMCAT_HOME>/temp/*`
   - `<TOMCAT_HOME>/webapps/leave-application-form*`
3. Rebuild and redeploy WAR
4. Start Tomcat again

## Notes

- Use Tomcat 9 for `javax.servlet` projects.
- Tomcat 10+ uses `jakarta.*` and needs code migration.
