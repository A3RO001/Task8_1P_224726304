<!DOCTYPE html>
<html>
<head>
    <title>Question 3</title>
</head>
<body>

    <h1>Q3</h1>

    <p>Solve the multiplication question below:</p>

    <form action="/q3" method="post">

        <label>Number 1:</label>
        <input type="text" name="number1" value="4" readonly>
        <br><br>

        <label>Number 2:</label>
        <input type="text" name="number2" value="3" readonly>
        <br><br>

        <label>Your Answer:</label>
        <input type="text" name="result">
        <br><br>

        <input type="submit" value="Submit">

    </form>

    <p style="color:red;">
        ${message}
    </p>

</body>
</html>