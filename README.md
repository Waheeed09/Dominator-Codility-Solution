# Dominator Finder

This project provides efficient solutions to find the dominator of an array.

A dominator is a value that appears in more than half of the elements in the array.
The algorithm returns the index of any occurrence of the dominator, or `-1` if it does not exist.

---

## Features

* Iterative solution (O(n)) using Boyer-Moore algorithm
* Recursive solution (O(n log n)) using Divide & Conquer
* Efficient for large input sizes
* Includes complexity analysis

---

## Problem Definition

Given an array `A` of `N` integers:

* Find a value that occurs in more than `N/2` elements
* Return any index of that value
* If no such value exists, return `-1`

---

## Complexity

| Approach  | Time Complexity | Space Complexity |
| --------- | --------------- | ---------------- |
| Iterative | O(n)            | O(1)             |
| Recursive | O(n log n)      | O(log n)         |

---

## Examples

### Example 1

```text id="v9mz0u"
Input:
A = [3, 4, 3, 2, 3, -1, 3, 3]

Output:
0 or 2 or 4 or 6 or 7
```

Explanation:
3 appears 5 times out of 8.

---

### Example 2

```text id="a4f0xg"
Input:
A = [1, 2, 1, 1, 3]

Output:
0 or 2 or 3
```

Explanation:
1 appears 3 times out of 5.

---

### Example 3

```text id="3df0x1"
Input:
A = [1, 2, 3, 4, 5]

Output:
-1
```

Explanation:
No dominator exists.

---

## Implementation Overview

### Iterative (Boyer-Moore)

* Finds a candidate in one pass
* Verifies it in a second pass

### Recursive (Divide & Conquer)

* Splits the array into halves
* Finds candidates recursively
* Compares frequencies to determine the dominator

---

## Usage

```java id="7h3c0r"
int[] A = {3, 4, 3, 2, 3, -1, 3, 3};

int result1 = solutionNonRecursive(A);
int result2 = solutionRecursive(A);

System.out.println(result1);
System.out.println(result2);
```

---

## Notes

* The returned index can be any valid occurrence
* Works with negative and large integers
* Handles empty arrays

---

## Author

Ahmed

