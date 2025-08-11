# Self-Dividing-Numbers
Leetcode Problem #728. Find out if a number is divisible by all its digits.

# Self Dividing Numbers

This repository contains a solution to LeetCode Problem [728. Self Dividing Numbers](https://leetcode.com/problems/self-dividing-numbers/), which is categorized as an easy-level algorithm question.

## Problem Statement

A **self-dividing number** is a number that is divisible by every digit it contains.  
For example:
- `128` is a self-dividing number because `128 % 1 == 0`, `128 % 2 == 0`, and `128 % 8 == 0`.
- `26` is **not** a self-dividing number because `26 % 6 != 0`.
- Any number containing the digit `0` is **not** a self-dividing number.

### Constraints
- The number must not contain the digit `0`.
- `left` and `right` define the inclusive range to check for such numbers.

## Input

Two integers:
- `left`: the starting number of the range
- `right`: the ending number of the range

## Output

A list of all self-dividing numbers in the range `[left, right]`.

### Example 1

Input: left = 1, right = 22

Output: [1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 15, 22]


### Example 2

Input: left = 47, right = 85

Output: [48, 55, 66, 77]

---
