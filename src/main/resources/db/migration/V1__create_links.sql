create table links (
                       id bigint generated always as identity primary key,
                       code varchar(10) not null unique,
                       url text not null,
                       created_at timestamptz not null default now()
);