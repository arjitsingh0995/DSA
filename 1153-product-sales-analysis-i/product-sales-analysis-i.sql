# Write your MySQL query statement below
Select p.product_name, s.year, s.price
from Sales s
join Product p 
On s.product_id = p.product_id