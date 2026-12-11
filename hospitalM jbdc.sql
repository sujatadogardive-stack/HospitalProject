CREATE DATABASE HospitalMange;

USE HospitalMange;


CREATE TABLE Patient (
    patient_id INT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    phone VARCHAR(15),
    address VARCHAR(200)
);

CREATE TABLE  Doctor (
    doctor_id INT PRIMARY KEY,
    name VARCHAR(100),
    specialization VARCHAR(100),
    phone VARCHAR(15),
    D_fee DOUBLE
);



CREATE TABLE  Appointment (
    appointment_id INT PRIMARY KEY,
    patient_id INT,
    doctor_id INT,
    appointment_date DATE,
    status VARCHAR(30),

    FOREIGN KEY (patient_id)
    REFERENCES Patient(patient_id),

    FOREIGN KEY (doctor_id)
    REFERENCES Doctor(doctor_id)
);


INSERT INTO Patient VALUES
(1, 'Rahul', 25, 'Male', '9876543210', 'Mumbai'),
(2, 'Priya', 22, 'Female', '9876543211', 'Navi Mumbai'),
(3, 'Amit', 30, 'Male', '9876543212', 'Thane'),
(4, 'Sneha', 28, 'Female', '9876543213', 'Panvel');



INSERT INTO Doctor VALUES
(1, 'Dr. Amit', 'Cardiologist', '9876543214', 500),
(2, 'Dr. Sneha', 'Dentist', '9876543215', 300),
(3, 'Dr. Rahul', 'Neurologist', '9876543216', 700),
(4, 'Dr. Priya', 'Dermatologist', '9876543217', 400);

INSERT INTO Appointment VALUES
(1, 1, 1, '2026-12-07', 'Booked'),
(2, 2, 2, '2026-12-08', 'Pending'),
(3, 3, 3, '2026-12-09', 'Booked'),
(4, 4, 4, '2026-12-10', 'Completed');

SELECT * FROM Patient;

SELECT * FROM Doctor;

SELECT * FROM Appointment;