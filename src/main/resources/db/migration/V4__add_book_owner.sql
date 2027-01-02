ALTER TABLE books
        ADD COLUMN owner_id BIGINT;

ALTER TABLE books
        ADD CONSTRAINT fk_books_owner
        FOREIGN KEY (owner_id) REFERENCES users(id);