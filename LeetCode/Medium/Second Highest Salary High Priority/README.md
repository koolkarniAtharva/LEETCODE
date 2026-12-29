# Second Highest Salary🔥 High Priority

| Field | Value |
|-------|-------|
| **Platform** | LeetCode |
| **Difficulty** | Medium |
| **Language** | mysql |
| **Solved On** | December 29, 2026 |
| **Link** | [View Problem](https://leetcode.com/problems/second-highest-salary/) |
| **Runtime** | 250 ms |
| **Memory** | 0B |

## Problem Description

<p>Table: <code>Employee</code></p>

<pre>+-------------+------+
| Column Name | Type |
+-------------+------+
| id          | int  |
| salary      | int  |
+-------------+------+
id is the primary key (column with unique values) for this table.
Each row of this table contains information about the salary of an employee.
</pre>

<p>&nbsp;</p>

<p>Write a solution to find&nbsp;the second highest <strong>distinct</strong> salary from the <code>Employee</code> table. If there is no second highest salary,&nbsp;return&nbsp;<code>null (return&nbsp;None in Pandas)</code>.</p>

<p>The result format is in the following example.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<pre><strong>Input:</strong> 
Employee table:
+----+--------+
| id | salary |
+----+--------+
| 1  | 100    |
| 2  | 200    |
| 3  | 300    |
+----+--------+
<strong>Output:</strong> 
+---------------------+
| SecondHighestSalary |
+---------------------+
| 200                 |
+---------------------+
</pre>

<p><strong class="example">Example 2:</strong></p>

<pre><strong>Input:</strong> 
Employee table:
+----+--------+
| id | salary |
+----+--------+
| 1  | 100    |
+----+--------+
<strong>Output:</strong> 
+---------------------+
| SecondHighestSalary |
+---------------------+
| null                |
+---------------------+
</pre>


##  Top Community Optimal Approach

<details>
<summary>Click to expand</summary>

**Title**: Beginner-friendly solution 😉
**Author**: [@ProfessionalMonk](https://leetcode.com/ProfessionalMonk/)
**Upvotes**: 441 👍
**Link**: [View Original Post](https://leetcode.com/problems/second-highest-salary/solutions/3855660/)

---


```
select
(select distinct Salary 
from Employee order by salary desc 
limit 1 offset 1) 
as SecondHighestSalary;
```
![1271c6fe-345b-4f3d-959e-d13e791111d7_1677726484.8832572.jpeg](https://assets.leetcode.com/users/images/a88698dc-41f4-45b5-a239-90f99b671dd8_1691027959.7221124.jpeg)


</details>
