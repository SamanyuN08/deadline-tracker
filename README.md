# deadline-tracker

The deadline tracker is a basic Java command-line tool that keeps all coursework deadlines in one place and shows what's due this week.

## The Problem

As a freshamn at Purdue University, all my assignments for my courses are spread across multiples sites such as brightspace, edstem, and pearson. This makes checking when they are due a time-consuming task and worrisome as I still feel like I'm missing something. To combat this, I build a tool that sorts every deadline into one list, sorted by due, and flags anything that is due within 48 hours.

## How it Works

![System diagram](docs/diagram.jpeg)

- Main.java runs the menu loop and handles user input and it will re-prompt the user on bad input instead of crashing.

- Deadline.java represents one deadline and knows how to convert itself to and from a CSV line.

- deadlineStorage.java loads 'deadlines.csv' on startup and rewrites it after every change. Blank lines and damaged (don't follow the criteria) are skipped and then given a warning on what better to do.

## Tech Stack
- Language: Java
- Libraries: Standard Library (java.time, java.util, etc)
- Storage: a local CSV file (deadlines.CSV)
- Tools: Git, Github, and VS Code

## Setup
1. Install a JDK
- javac -version to make sure it's approved.

2. Clone and run:
- git clone https://github.com/SamanyuN08/deadline-tracker 
cd deadline-tracker
- javac *.java
java Main

## Example Run
-- Deadline Tracker --
1. Add Deadline
2. View this Week
3. View Deadlines
4. Mark Deadline as Done
5. Delete Deadline
6. View by Course
7. Exit
Enter your choice: 1
Course (ex: CS 180): CS 180
Title (ex: Project 4): Midterm 4
Type (ex: Assignment, Quiz, Exam): Exam
Due Date (yyyy-MM-dd HH:mm, ex: 2026-12-02 23:59): 
2026-12-02 23:59
Added Midterm 4

-- Deadline Tracker --
1. Add Deadline
2. View this Week
3. View Deadlines
4. Mark Deadline as Done
5. Delete Deadline
6. View by Course
7. Exit
Enter your choice: 7
Exiting Deadline Tracker. Goodbye!
samanyunarisetty@Mac deadline-tracker % 

## Roadmap

MVP
    - Add a deadline (course, title, type, due date) - DONE
    - Save to and load from a CSV file - DONE
    - Show deadlines due in the next 7 days, sorted by date - DONE
    - Flag deadlines due within 48 hours - DONE
    - Mark a deadlines done or delete it - DONE
    - Handle bad inputed and damaged files without crashing - DONE

Schedule features
    - Filter deadlines by course - DONE
    - Import deadlines from a Brightspace calendar (.ics) file
    - Edit an existing deadline
    - Recurring deadlines (weekly attendences, quizzes, etc)
    - Weekly summary per course
