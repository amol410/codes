HOW TO RUN (Mac and Windows)
============================

There are two questions, each solved in Java, C++ and Python:

  S6 Q1 Maximum Root-to-Leaf Path Sum
  S6 Q2 Top K Largest Elements

Every program runs its own test cases and prints PASS or FAIL for each,
then a summary line such as "9 passed, 0 failed".

Requirements
------------
  Java    : JDK 8 or newer
  C++     : any C++11 compiler (g++, clang++, MinGW, or Visual Studio)
  Python  : Python 3.6 or newer

File names contain spaces, so keep the quotes in the commands below.
First open a terminal (Mac: Terminal, Windows: Command Prompt or PowerShell)
and go into one of the two question folders, for example:

  cd "S6 Q2 Top K Largest Elements"


MAC
---
Java:
  javac Main.java
  java Main

C++:
  clang++ -std=c++11 "Top K Largest Elements.cpp" -o program
  ./program

Python:
  python3 "Top K Largest Elements.py"


WINDOWS
-------
Java:
  javac Main.java
  java Main

C++ with MinGW (g++):
  g++ -std=c++11 "Top K Largest Elements.cpp" -o program.exe
  .\program.exe

C++ with Visual Studio (open "Developer Command Prompt for VS"):
  cl /EHsc "Top K Largest Elements.cpp" /Fe:program.exe
  .\program.exe

Python:
  python "Top K Largest Elements.py"
  (or:  py "Top K Largest Elements.py")


For the other folder, replace the file names with
"Maximum Root-to-Leaf Path Sum.cpp" and "Maximum Root-to-Leaf Path Sum.py".
Both folders contain a Main.java, so the Java commands are the same.
