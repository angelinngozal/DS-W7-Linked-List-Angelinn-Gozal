1. Why does a linked list need a head variable?
    a linked list need a head variable because this part acts as an "entry point", 
    whereas it stores the memory address of the first node. 

2. Why does each node store a next reference?
    each node stores a next reference in order to show which is the next node. It works almost alike as a "navigator",
    to know which piece of data comes after.

3. Why is insertion at the beginning easier in linked list than in array?
    at the beginning, insertion is easier in linked list than in array, this is because, in linked list, we don't have to move anything, we just need to plug the new item into the front and point it to the rest of the chain, while in array, we have to push every single item over one spot to make room at the front.

4. In insertAtBeginning(), why do we write:
newNode.next = head;
head = newNode;
in that order?
    we write it in that order so that we will still have the existing list so it stays attached to the new node before we officially declare the new node as the start. If we change head = newNode first, we'll lose the address of the rest of the list.

5. In display(), what would happen if we accidentally wrote:
while (current.next != null)
instead of:
while (current != null)
    if we use current.next != null, the loop stops as soon as it reaches the last node.
    and as the loop ends there, it won't print the data inside that last node, which means that we'll always
    miss the last item in your list.

6. Which structure is better for fast random access?
    for fast random access, array is a better structure. This is because, if we use array, we just need to put in the index of the data we want. Whereas, if we use linked list, we have to start at the head and count through every node until we get there. 

7. Which structure is better for frequent insertion at the beginning?
    for frequent insertion at the beginning, linked list is better, and this is because we just have to plug it in without having to move anything.

8. Why does linked list use more memory than array?
    linked list use more memory than array because array only stores the data, while linked list has to store the data plus a pointer (the next reference) for every single node. This extra "address" information takes up additional space.