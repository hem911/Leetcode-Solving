select 
left(trans_date,7) as month,
country,
count(*) as trans_count,
sum(state='approved') as approved_count,
sum(amount) as trans_total_amount ,
sum((state='approved')*amount) as approved_total_amount 
from transactions 
group by year(trans_date),month(trans_date),country