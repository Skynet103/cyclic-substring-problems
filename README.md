# Cyclic Substring Problems

## 🔗 GitHub Repository
[Click here to view the repository](https://github.com/Skynet103/cyclic-substring-problems)

# Cyclic Substring Problems

This repository contains solutions to two DSA problems implemented in Java.

---

##  Problem 1: Cyclic Substring Maximum Sum

### 🔹 Problem Statement
Given a string consisting of lowercase alphabets, each character has a value:
a = 1, b = 2, ..., z = 26.

Find the maximum sum of any cyclic substring such that no character repeats.

### 🔹 Approach
- Use **Sliding Window + HashSet**
- Duplicate string (S + S) to handle cyclic nature
- Maintain window with unique characters
- Track maximum sum

### 🔹 Time Complexity
O(n)

---

##  Problem 2: Array Transformation Cost Minimization

### 🔹 Problem Statement
Given an array, you can add or subtract K from any element.
Make all elements equal with minimum operations.

### 🔹 Approach
- Check if all elements have same remainder modulo K
- Convert array into normalized form
- Find **median**
- Calculate total operations using absolute difference

### 🔹 Time Complexity
O(n log n)

---

##  Files Included

- `Problem1.java` → Cyclic substring solution
- `Problem2.java` → Array transformation solution

---

##  How to Run

### Compile:
```bash
javac Problem1.java
javac Problem2.java