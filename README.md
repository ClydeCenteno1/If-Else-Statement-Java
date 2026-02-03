# User Information Validator

An interactive Java console application that demonstrates conditional logic through user categorization based on name, age, and student status.

## 🎯 Overview

This project showcases fundamental programming concepts including conditional statements, user input validation, and decision-making logic in Java. The application collects user information and provides personalized responses based on various criteria.

## ✨ Features

- **Interactive User Input** - Collects name, age, and student status
- **Smart Name Validation** - Checks for empty name entries
- **Age-Based Categorization** - Classifies users into age groups (Senior, Adult, Teenager, Child)
- **Boolean Logic Handling** - Verifies student status
- **Input Validation** - Handles edge cases like negative ages
- **Clean Console Interface** - User-friendly prompts and responses

## 🚀 Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line

### Installation

1. Clone the repository
```bash
git clone https://github.com/yourusername/user-info-validator.git
```

2. Navigate to the project directory
```bash
cd user-info-validator
```

3. Compile the Java file
```bash
javac Main.java
```

4. Run the program
```bash
java Main
```

## 💻 Usage

The program will prompt you for three pieces of information:

1. **Name** - Your full name
2. **Age** - Your age in years
3. **Student Status** - Whether you're an RTU student (true/false)

### Sample Output

```
What is your name: John Doe
How old are you: 20
Are you a student of RTU? (true/false): true

Hello, John Doe
You are an ADULT!
You are a student of RTU!
```

## 🔍 Logic Breakdown

### Name Validation
```java
if(name.isEmpty()){
    System.out.println("Please write your name.");
}
else{
    System.out.println("Hello, "+name);
}
```

### Age Classification
- **Senior**: 65+ years old
- **Adult**: 18-64 years old
- **Teenager**: 13-17 years old
- **Child**: 0-12 years old
- **Invalid**: Negative age (not yet born)

### Student Verification
- Confirms RTU (Rizal Technological University) student status
- Boolean input handling (true/false)

## 🛠️ Technical Details

- **Language:** Java
- **Input Method:** Scanner class
- **Data Types:** String, int, boolean
- **Control Structures:** if-else statements, else-if chains
- **Validation:** Empty string checking, range validation

## 📚 What I Learned

- Implementing conditional logic with if-else statements
- Chaining multiple conditions using else-if
- Working with different data types (String, int, boolean)
- Input validation and edge case handling
- Importance of proper resource management (scanner.close())
- Creating user-friendly console applications
- Logical flow control and decision trees

## 🐛 Known Issues & Edge Cases

### Current Limitations
1. **Age Logic Order** - The teenager check (age >= 13) comes after the adult check, making it unreachable for ages 13-17
2. **Negative Age Handling** - Negative ages are checked after adult/senior checks
3. **Name Spaces** - Multiple spaces are accepted as valid names
4. **Input Type Mismatch** - Entering text when a number is expected causes crashes

### Recommended Fixes
```java
// Improved age classification
if(age < 0){
    System.out.println("You haven't been born yet!");
}
else if(age < 13){
    System.out.println("You are a CHILD!");
}
else if(age < 18){
    System.out.println("You are a TEENAGER!");
}
else if(age < 65){
    System.out.println("You are an ADULT!");
}
else{
    System.out.println("You are a Senior!");
}
```

## 🔮 Future Enhancements

- [ ] Add input validation with try-catch blocks
- [ ] Implement trim() for name to handle whitespace
- [ ] Add more age categories (young adult, middle-aged)
- [ ] Support for multiple universities
- [ ] GUI implementation using JavaFX
- [ ] Store user data in a file or database
- [ ] Add email and phone number validation
- [ ] Create a user registration system
- [ ] Multi-language support

## 💡 Use Cases

This project demonstrates skills applicable to:

- **User Registration Systems** - Account creation with validation
- **Form Processing** - Data collection and verification
- **Access Control** - Age-based content restrictions
- **Student Management Systems** - Academic enrollment verification
- **Survey Applications** - Data categorization and analysis

## 🎓 Concepts Demonstrated

1. **Conditional Logic** - if, else if, else statements
2. **User Input Handling** - Scanner class usage
3. **Data Validation** - Empty string and range checking
4. **Boolean Logic** - Working with true/false values
5. **String Methods** - isEmpty() function
6. **Code Organization** - Logical grouping of related checks
7. **Resource Management** - Proper scanner closure

## 📝 Code Quality Notes

### Strengths
✅ Clear comments organizing code sections  
✅ Descriptive variable names  
✅ Proper resource management with scanner.close()  
✅ Multiple data type handling  
✅ User-friendly prompts

### Areas for Improvement
⚠️ Fix conditional statement order for accurate age classification  
⚠️ Add exception handling for invalid inputs  
⚠️ Implement more robust name validation  
⚠️ Consider extracting validation logic into separate methods

## 📖 Learning Resources

- [Oracle Java Tutorial - Control Flow](https://docs.oracle.com/javase/tutorial/java/nutsandbolts/flow.html)
- [Java Scanner Class Documentation](https://docs.oracle.com/javase/8/docs/api/java/util/Scanner.html)
- [String Methods in Java](https://docs.oracle.com/javase/8/docs/api/java/lang/String.html)

## 📝 License

This project is open source and available under the [MIT License](LICENSE).

## 👤 Author

**Your Name**

- GitHub: [@ClydeCenteno1](https://github.com/ClydeCenteno1)
- Email: centenoclydeamiel@gmail.com

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

### How to Contribute

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/ImprovedValidation`)
3. Commit your changes (`git commit -m 'Add input exception handling'`)
4. Push to the branch (`git push origin feature/ImprovedValidation`)
5. Open a Pull Request

### Suggested Contributions
- Fix the age classification logic
- Add input validation for non-numeric age entries
- Implement name trimming and validation
- Create unit tests

---

⭐ If you found this project helpful for learning conditional statements in Java, please give it a star!

**Happy Coding!** 💻
