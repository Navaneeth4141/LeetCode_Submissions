# Write your MySQL query statement below
select user_id, concat(upper(left(trim(' ' from name), 1)), lower(right(trim(' ' from name), length(trim(name)) - 1))) as name from Users order by user_id;
