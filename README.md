# String Character Frequency Counter

A simple Java console application that counts the frequency of each character in a given string, preserving the order of their first appearance.

## Features

- **Preserves Order**: Uses `LinkedHashMap` to maintain the order of first appearance
- **Efficient**: O(n) time complexity with minimal memory overhead
- **Case Sensitive**: Treats 'A' and 'a' as different characters
- **Unicode Support**: Works with UTF-16 characters
- **Clean Output**: Skips spaces in the displayed result

## Example

**Input:**
```
Hello World
```

**Output:**
```
H:1, e:1, l:3, o:2, W:1, r:1, d:1
```

## Prerequisites

- Java JDK 8 or higher
- Git (for cloning the repository)

## Installation & Usage

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/StringCharFrequency.git
cd StringCharFrequency
```

### Step 2: Compile the Source Code

```bash
javac -d out src/Main.java
```

This creates the compiled `.class` files in the `out` directory.

### Step 3: Run the Application

```bash
java -cp out org.example.Main
```

### Step 4: Enter Your String

When prompted, type any string and press Enter:

```
Enter a string:
Hello World
H:1, e:1, l:3, o:2, W:1, r:1, d:1
```

## Project Structure

```
StringCharFrequency/
├── src/
│   └── Main.java       # Main application source code
├── out/                # Compiled class files (generated after build)
├── .gitignore          # Git ignore rules
└── README.md           # This file
```

## How It Works

1. The program reads a string from the console
2. It iterates through each character, counting occurrences using a `LinkedHashMap`
3. The map preserves insertion order, so output follows the order of first appearance
4. Spaces are counted but not displayed in the final output
5. Results are formatted as `character:count` pairs

## Edge Cases

| Input | Output |
|-------|--------|
| Empty string | `No characters to analyze.` |
| Single character `a` | `a:1` |
| All spaces | `No characters to analyze.` (spaces are skipped) |
| Special characters `@#$` | `@:1, #:1, $:1` |

## License

This project is open source and available under the [MIT License](LICENSE).

## Contributing

Contributions are welcome! Feel free to:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/improvement`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/improvement`)
5. Open a Pull Request
