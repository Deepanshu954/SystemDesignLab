-- V1 created an admin account whose password is written in this public repository.
-- The password check keeps an account whose password was changed.
DELETE FROM users
WHERE email = 'admin@systemdesignlab.dev'
  AND password_hash = '$2a$12$QTbDhmACWmdgLACjuMPocucdrZfQCykvhi1mDLc2CIIy.pn/bfrwm';
