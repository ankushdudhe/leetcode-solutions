# Write your MySQL query statement below
select firstName,lastName,city,state from Person as p  left JOIN  Address as a on p.personId = a.personId;