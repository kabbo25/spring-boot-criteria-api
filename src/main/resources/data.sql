-- Departments Table
INSERT INTO departments (id, name, location) VALUES
(1, 'Engineering', 'Dhaka'),
(2, 'Sales', 'Chittagong'),
(3, 'HR', 'Dhaka');

-- Users Table
INSERT INTO users (id, username, email, active, department_id) VALUES
(1, 'alice', 'alice@example.com', true, 1),
(2, 'bob', 'bob@example.com', true, 1),
(3, 'charlie', 'charlie@test.com', false, 2),
(4, 'david', 'david@example.com', true, 2),
(5, 'eve', 'eve@example.com', false, 3),
(6, 'frank', 'frank@test.com', true, NULL);
