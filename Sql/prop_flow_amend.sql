create table if not exists prop_flow_amend(
amend_id bigint not null,
flow_id bigint null,
amended_by varchar(255) null,
amended_string varchar(255) null,
previous_version varchar(255) null,
new_version varchar(255) null,
change_summary varchar(255) null,
approval_status varchar(255) null,
approved_by varchar(255) null,
approved_string varchar(255) null,
remarks varchar(255) null,
constraint prop_flow_amend_pk primary key(amend_id));