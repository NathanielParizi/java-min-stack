# Min Stack in Java

Each linked node stores its value and the smallest value from that node to the bottom of the stack. A push compares the incoming value with the current minimum. A pop exposes the previous node, which already holds the correct minimum for the remaining stack.

Push 5, 2, and 2. The minimum is 2. Popping once leaves the earlier 2 in place, so the minimum stays 2. Popping again restores 5 as the minimum.

## Operations and Big O complexity

| Operation | Behavior | Worst-case time |
| --- | --- | --- |
| push(value) | Add the value at the top | O(1) |
| pop() | Remove and return the top value | O(1) |
| top() | Read the top value | O(1) |
| getMin() | Read the smallest value | O(1) |

The stack uses **O(n) space** for n elements. Each operation uses O(1) additional space. Calling pop, top, or getMin on an empty stack throws NoSuchElementException.

## Run

```sh
javac MinStack.java
java MinStack
```

Expected output

```text
2
2
5
```
