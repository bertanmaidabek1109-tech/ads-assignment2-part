# Singly Linked List (Java)

This project implements basic operations on a **singly linked list** in Java.

---

## 📌 Tasks and Descriptions

### 1. Add element to the beginning (`addFirst`)
Adds a new node at the start of the list.

**Description:**
A new node is created and its `next` pointer is set to the current head. Then the head is updated to this new node.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 2. Add element to the end (`addLast`)
Adds a new node at the end of the list.

**Description:**
The list is traversed until the last node is reached. The `next` pointer of the last node is then set to the new node.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 3. Remove last element (`removeLast`)
Removes the last node from the list.

**Description:**
The list is traversed to find the second-to-last node. Its `next` pointer is set to `null`, removing the last node.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 4. Print all elements (`printList`)
Displays all elements of the list.

**Description:**
Starting from the head, each node’s value is printed until the end of the list (`null`) is reached.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 5. Search for an element (`search`)
Checks whether a specific value exists in the list.

**Description:**
The list is traversed node by node. If a node with the target value is found, the function returns `true`; otherwise, it returns `false`.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 6. Insert at a given position (`insertAt`)
Inserts a node at a specified index (0-based).

**Description:**
The list is traversed to the desired position. The new node is inserted by adjusting the `next` pointers of surrounding nodes.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 7. Remove element by value (`removeByValue`)
Removes the first occurrence of a given value.

**Description:**
The list is traversed to find the node containing the value. The previous node’s `next` pointer is updated to skip the target node.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 8. Combine two linked lists (`combine`)
Merges another linked list with the current list.

**Description:**
The last node of the first list is connected to the head of the second list, combining both lists into one.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 9. Reverse the linked list (`reverse`)
Reverses the order of nodes in the list.

**Description:**
The direction of each node’s `next` pointer is changed so that the list is reversed. The head is updated to the last node.

📷 Screenshot:
<!-- Add screenshot here -->

---

### 10. Sort the linked list (`sort`)
Sorts the elements of the list (Insertion Sort).

**Description:**
A new sorted list is built by inserting each element from the original list into its correct position.

📷 Screenshot:
<!-- Add screenshot here -->

---

## 🚀 Conclusion

This project demonstrates the core operations of a singly linked list and helps understand how dynamic data structures work in Java.

---
