def menu():
    L1 = [1, 2, 3, 4, 5]
    
    while True:
        print("--- MAIN MENU ---")
        print("[1] Add Element")
        print("[2] Remove Element")
        print("[3] Display Element")
        print("[4] Search (index)")
        print("[5] Min, Max")
        print("[6] Update Element")
        print("[7] Occurrences (count), Reverse")
        print("[8] Exit")
        
        choice = input("Enter choice: ")
        
        match choice:
            case "1":
                print("[a] Insert")
                print("[b] Append")
                choice1 = input("Enter choice: ")
                if choice1.lower() == "a":
                    loc = int(input("Enter index position: "))
                    el = int(input("Enter Element: "))
                    L1.insert(loc, el)
                elif choice1.lower() == "b":
                    el = int(input("Enter Element: "))
                    L1.append(el)
                print(f"Updated List: {L1}")
                
            case "2":
                print("[a] Remove (by value)")
                print("[b] Pop (by index)")
                choice1 = input("Enter choice: ")
                if choice1.lower() == "a":
                    el = int(input("Enter Element to remove: "))
                    if el in L1:
                        L1.remove(el)
                    else:
                        print("Element not found.")
                elif choice1.lower() == "b":
                    loc = int(input("Enter index to pop: "))
                    if 0 <= loc < len(L1):
                        L1.pop(loc)
                    else:
                        print("Invalid index.")
                print(f"Updated List: {L1}")
                
            case "3":
                print(f"Current List: {L1}")
                
            case "4":
                el = int(input("Enter Element to search for: "))
                if el in L1:
                    print(f"Element {el} found at index: {L1.index(el)}")
                else:
                    print("Element not found.")
                    
            case "5":
                if L1:
                    print(f"Minimum value: {min(L1)}")
                    print(f"Maximum value: {max(L1)}")
                else:
                    print("List is empty.")
                    
            case "6":
                loc = int(input("Enter index to update: "))
                if 0 <= loc < len(L1):
                    el = int(input("Enter new Element: "))
                    L1[loc] = el
                    print(f"Updated List: {L1}")
                else:
                    print("Invalid index.")
                    
            case "7":
                print("[a] Count Occurrences")
                print("[b] Reverse List")
                choice1 = input("Enter choice: ")
                if choice1.lower() == "a":
                    el = int(input("Enter Element to count: "))
                    print(f"Occurrences of {el}: {L1.count(el)}")
                elif choice1.lower() == "b":
                    L1.reverse()
                    print(f"Reversed List: {L1}")
                    
            case "8":
                print("Exiting program.")
                break
                
            case _:
                print("Invalid choice. Please try again.")
                
        # Ask to continue
        if choice != "8":
            cont = input("\nDo you want to go back to Main Menu? (y/n): ")
            if cont.lower() != 'y':
                print("Exiting program.")
                break

if __name__ == "__main__":
    menu()