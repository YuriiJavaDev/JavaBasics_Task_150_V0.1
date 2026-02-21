# Global Constants and Static Access (JavaBasics_Task_150_V0.1)

## 📖 Description
This project demonstrates how to create a globally accessible constant in Java. By combining `public`, `static`, and `final` modifiers, we create a value that belongs to the class itself, remains immutable, and can be accessed from any other part of the application without instantiating the class.

## 📋 Requirements Compliance
- **Task**: Create a `MathFormulas` class with a `PI_VALUE` constant.
- **Modifiers**: Use `public static final` for the constant.
- **Access**: Access the constant directly via the class name in the `main` method.
- **Data**: PI value 3.1415926535.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
- **public**: Makes the constant visible to all other classes.
- **static**: Means the variable belongs to the class, not to instances of the class. It is loaded into memory only once.
- **final**: Ensures the value cannot be modified after initialization.
- **Class-level access**: Shows the standard way to organize utility constants in separate configuration or formula classes.

## 📋 Expected result
```text
The value of PI is: 3.1415926535
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── MathFormulas.java
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class MathFormulas {
    public static final double PI_VALUE = 3.1415926535;
}
```
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {

        double pi = MathFormulas.PI_VALUE;

        System.out.println("The value of PI is: " + pi);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
