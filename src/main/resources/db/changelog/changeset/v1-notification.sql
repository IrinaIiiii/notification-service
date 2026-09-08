create table if not exists notifications (
    id UUID primary key default gen_random_uuid(),
    notificationType varchar(15) not null,
    notificationStatus varchar(15) not null,
    recipient varchar(100) not null,
    payload varchar(100) not null,
    createdAt timestamp not null

    );

