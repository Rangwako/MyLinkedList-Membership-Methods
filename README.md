# MyLinkedList Membership Methods

This project implements a **generic linked list in Java** with two key methods:  

1. **`isMember()`** – Determines whether a specific object is present in the calling linked list.  
2. **`missing()`** – Receives a second linked list and returns a third list containing all elements of the parameter list that are **not present** in the calling list.  

The project includes a **test program** to thoroughly validate these methods using **Integer values**.

---

## Features

- Generic linked list implementation.
- Membership check using `isMember()`.
- Difference computation using `missing()`.
- Thoroughly tested with integers.

---

## Design Approach (4-Step Method)

1. **Diagram**
   - Visual representation of linked list nodes and connections.
   - Example for `isMember()` and `missing()` operations.

2. **General Case**
   - `isMember()` iterates through nodes comparing values.
   - `missing()` iterates through the second list and adds elements not found in the first list to a new list.

3. **Special Cases**
   - Empty list(s).
   - All elements present / none present.
   - Duplicate values.

4. **Code**
   - Implementation in Java (`MyLinkedList.java` and `TestMyLinkedList.java`).

---

## Usage

1. Clone the repository:
```bash
git clone https://github.com/your-username/MyLinkedList-Membership-Methods.git
cd MyLinkedList-Membership-Methods
