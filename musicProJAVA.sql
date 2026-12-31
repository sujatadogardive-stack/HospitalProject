CREATE DATABASE MusicLibrary;

USE MusicLibrary;

-- Artist Table
CREATE TABLE Artist (
    artist_id INT PRIMARY KEY AUTO_INCREMENT,
    artist_name VARCHAR(100)
);

-- Album Table
CREATE TABLE Album (
    album_id INT PRIMARY KEY AUTO_INCREMENT,
    album_name VARCHAR(100),
    artist_id INT,
    FOREIGN KEY (artist_id) REFERENCES Artist(artist_id)
);

-- Song Table
CREATE TABLE Song (
    song_id INT PRIMARY KEY AUTO_INCREMENT,
    song_name VARCHAR(100),
    artist_id INT,
    album_id INT,
    duration VARCHAR(10),
    FOREIGN KEY (artist_id) REFERENCES Artist(artist_id),
    FOREIGN KEY (album_id) REFERENCES Album(album_id)
);

-- Playlist Table
CREATE TABLE Playlist (
    playlist_id INT PRIMARY KEY AUTO_INCREMENT,
    playlist_name VARCHAR(100)
);

-- Playlist Songs Table
CREATE TABLE Playlist_Songs (
    playlist_id INT,
    song_id INT,
    PRIMARY KEY (playlist_id, song_id),
    FOREIGN KEY (playlist_id) REFERENCES Playlist(playlist_id),
    FOREIGN KEY (song_id) REFERENCES Song(song_id)
);

-- Insert Artists
INSERT INTO Artist (artist_name) VALUES
('Arijit Singh'),
('Shreya Ghoshal'),
('Jubin Nautiyal'),
('ranu mandal');

-- Insert Albums
INSERT INTO Album (album_name, artist_id) VALUES
('Aashiqui 2', 1),
('Romantic Hits', 2),
('Love Songs', 3),
('masti song',4);

-- Insert Songs
INSERT INTO Song (song_name, artist_id, album_id, duration) VALUES
('Tum Hi Ho', 1, 1, '4:22'),
('Darkhast', 2, 2, '5:30'),
('Kesariya', 3, 3, '5:28'),
('Zingat',2,2,'4.03'),
('Aye udi udi',1,2,'3.5');

-- Check Songs
SELECT * FROM Song;

-- Check Artists
SELECT * FROM Artist;

-- Check Albums
SELECT * FROM Album;