# Run Length Encoding (Java)

This project implements Run Length Encoding (RLE) in Java.
The program reads a string from standard input (keyboard) and outputs its encoded form.

## How it works
The algorithm iterates once through the input string, counts consecutive identical characters,
and appends each character followed by its count to the result using a `StringBuilder`.

## Complexity
- Time Complexity: O(n)
- Space Complexity: O(n)

## Examples

### Example 1
Input:
aaabccccddeeeefffgggggg

Output:
a3b1c4d2e4f3g6

### Example 2
Input:
AAAaaa1111!!@@@BBBBccccDDDDDD

Output:
A3a314!2@3B4c4D6

## Usage
Compile and run the program, then enter the string to encode when prompted.
