[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/ewyfEmQv)
# CSE300 Software Engineering Lab Test

**Duration: 1 hour 30 minutes**

**Full Marks: 20**

**Pass Marks: 10**

## Instructions

- Work individually on your lab machine.
- Submit: 

  1. Your Git repository URL (e.g., via GitHub Classroom link provided), 
  2. Starter code is provided in this repository. You are required to make your changes and push your changes in this repository.
  3. A brief written report (500 words) documenting your steps, and learning.
  3. You are required to write your report on the README.md of on the provided section.

- No collaboration during the test; each student is required to work independently.


## Task Scenario

You are developing an inventory management system for a retail business. The provided `InventoryManager.java` class handles adding/removing stock items but has potential defects (e.g., unhandled edge cases). Your goal is to apply SCM to manage changes and QA/Testing to ensure quality.

### Part 1 SCM with Git (5 Marks)

1. Clone the provided GitHub Classroom repository to your local computer.
2. Create a feature branch named `feature-validation`. 
3. Modify the `addItem` method to add input validation (e.g., prevent negative quantities).
4. Commit the change with a meaningful message. 
5. Create a bug-fix branch named `bugfix`
6. Fix a bug in `removeItem`. Commit accordingly. 
7. Merge both branches into main (resolve any conflicts if needed). 
8. Tag the merge commit as "v1.0-release".

**Expected Output:** At least 4 commits, 2 branches merged, and a tag.

### Part 2 Unit Testing with JUnit (10 Marks)

1. Create a Test Case file for testing `InventoryManager.java` class.
2. Write at least 3 unit tests for each method and 1 integration-like test:
   
   - Test methods with valid inputs (e.g., quantity > 0).
   - Test methods with invalid inputs (e.g., quantity = 0).
   - Test methods for exceptions for invalid inputs (e.g., quantity < 0).
   - Test `addItem` followed by `removeItem` and verify stock update.

3. Run tests and ensure 100% pass.
4. Commit and push your changes to the assigned GitHub Classroom repository.

### Part 3 Written Report (5 Marks)

1. Update provided section with your reflective report (500 words) for this lab test.
2. In your report: 
   - Explain your SCM process (e.g., why branching helps change management) and include Git commands used.
   - Discuss how these tests ensure software quality and align with business goals (e.g., preventing invalid stock entries in retail). 
   - Include test results (pass/fail screenshots).

### Your Submission
**Full Name:**

**Reflection:**




