CREATE TABLE quiz
(
    id     SERIAL,
    title VARCHAR(255)       NULL,
    CONSTRAINT pk_quiz PRIMARY KEY (id)
);

CREATE TABLE quiz_question_ids
(
    quiz_id      INT NOT NULL,
    question_ids INT NULL
);

ALTER TABLE quiz_question_ids
    ADD CONSTRAINT fk_quiz_questionids_on_quiz FOREIGN KEY (quiz_id) REFERENCES quiz (id);