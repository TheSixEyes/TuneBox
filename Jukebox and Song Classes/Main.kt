/************************************************************
Name: Taylor Bethke
Date: 10/1/2025
Assignment: Jukebox and Song Classes
Class Number: 217
Description: Main program to interact with the Jukebox
 ***********************************************************/
import java.io.File

const val SONGS_FILE = "songs.txt"

fun main() {
    val jukebox = Jukebox()

    // Load songs from file
    loadSongsFromFile(jukebox)

    var running = true
    while (running) {
        displayMenu()
        print("Enter your choice: ")
        val choice = readLine()?.trim() ?: ""

        when (choice) {
            "1" -> listAllSongs(jukebox)
            "2" -> showSongsLongerThan(jukebox)
            "3" -> showSongsByArtist(jukebox)
            "4" -> playSong(jukebox)
            "5" -> addNewSong(jukebox)
            "6" -> deleteSong(jukebox)
            "7" -> updateSong(jukebox)
            "8" -> {
                saveSongsToFile(jukebox)
                println("Songs saved. Goodbye!")
                running = false
            }
            else -> println("Invalid choice. Please try again.")
        }

        if (running) {
            println("\nPress Enter to continue...")
            readLine()
        }
    }
}

fun displayMenu() {
    println("\n" + "=".repeat(50))
    println("JUKEBOX MENU")
    println("=".repeat(50))
    println("1. List all songs in the jukebox")
    println("2. Show songs longer than a specific duration")
    println("3. Show songs by a specific artist")
    println("4. Play a song")
    println("5. Add a new song")
    println("6. Delete a song")
    println("7. Update a song")
    println("8. Quit (saves automatically)")
    println("=".repeat(50))
}

fun loadSongsFromFile(jukebox: Jukebox) {
    val file = File(SONGS_FILE)
    if (file.exists()) {
        try {
            file.forEachLine { line ->
                if (line.isNotBlank()) {
                    val song = Song.fromTabDelimitedString(line)
                    if (song != null) {
                        jukebox.addSong(song)
                    }
                }
            }
            println("Loaded ${jukebox.getSongCount()} songs from file.")
        } catch (e: Exception) {
            println("Error loading songs: ${e.message}")
        }
    } else {
        println("No existing songs file found. Starting with empty jukebox.")
    }
}

fun saveSongsToFile(jukebox: Jukebox) {
    try {
        val file = File(SONGS_FILE)
        file.bufferedWriter().use { writer ->
            jukebox.getAllSongs().forEach { song ->
                writer.write(song.toTabDelimitedString())
                writer.newLine()
            }
        }
        println("Successfully saved ${jukebox.getSongCount()} songs to file.")
    } catch (e: Exception) {
        println("Error saving songs: ${e.message}")
    }
}

fun listAllSongs(jukebox: Jukebox) {
    val songs = jukebox.getAllSongs()
    if (songs.isEmpty()) {
        println("\nNo songs in the jukebox.")
    } else {
        println("\n--- ALL SONGS ---")
        songs.forEachIndexed { index, song ->
            println("${index + 1}. $song")
        }
        println("\nTotal songs: ${songs.size}")
    }
}

fun showSongsLongerThan(jukebox: Jukebox) {
    print("\nEnter minimum duration in seconds: ")
    val input = readLine()?.trim() ?: ""
    val seconds = input.toIntOrNull()

    if (seconds == null) {
        println("Invalid input. Please enter a number.")
        return
    }

    val songs = jukebox.getSongsLongerThan(seconds)
    if (songs.isEmpty()) {
        println("\nNo songs found longer than $seconds seconds.")
    } else {
        println("\n--- SONGS LONGER THAN $seconds SECONDS ---")
        songs.forEachIndexed { index, song ->
            println("${index + 1}. $song")
        }
        println("\nFound ${songs.size} song(s).")
    }
}

fun showSongsByArtist(jukebox: Jukebox) {
    print("\nEnter artist name: ")
    val artist = readLine()?.trim() ?: ""

    if (artist.isBlank()) {
        println("Artist name cannot be empty.")
        return
    }

    val songs = jukebox.getSongsByArtist(artist)
    if (songs.isEmpty()) {
        println("\nNo songs found by artist: $artist")
    } else {
        println("\n--- SONGS BY $artist ---")
        songs.forEachIndexed { index, song ->
            println("${index + 1}. $song")
        }
        println("\nFound ${songs.size} song(s).")
    }
}

fun playSong(jukebox: Jukebox) {
    val songs = jukebox.getAllSongs()
    if (songs.isEmpty()) {
        println("\nNo songs in the jukebox to play.")
        return
    }

    println("\n--- SELECT A SONG TO PLAY ---")
    songs.forEachIndexed { index, song ->
        println("${index + 1}. ${song.title} - ${song.artist}")
    }

    print("\nEnter song number to play: ")
    val input = readLine()?.trim() ?: ""
    val songNum = input.toIntOrNull()

    if (songNum == null || songNum < 1 || songNum > songs.size) {
        println("Invalid song number.")
        return
    }

    val song = jukebox.getSong(songNum - 1)
    if (song != null) {
        println("\n♪♫ NOW PLAYING ♫♪")
        println("=".repeat(50))
        println(song)
        println("=".repeat(50))
    }
}

fun addNewSong(jukebox: Jukebox) {
    println("\n--- ADD NEW SONG ---")

    print("Enter title: ")
    val title = readLine()?.trim() ?: ""

    print("Enter artist: ")
    val artist = readLine()?.trim() ?: ""

    print("Enter album: ")
    val album = readLine()?.trim() ?: ""

    print("Enter year: ")
    val yearInput = readLine()?.trim() ?: ""
    val year = yearInput.toIntOrNull() ?: 0

    print("Enter comments: ")
    val comments = readLine()?.trim() ?: ""

    print("Enter length in seconds: ")
    val lengthInput = readLine()?.trim() ?: ""
    val length = lengthInput.toIntOrNull() ?: 0

    val song = Song(title, artist, album, year, comments, length)
    if (jukebox.addSong(song)) {
        println("\nSong added successfully!")
    } else {
        println("\nFailed to add song.")
    }
}

fun deleteSong(jukebox: Jukebox) {
    val songs = jukebox.getAllSongs()
    if (songs.isEmpty()) {
        println("\nNo songs in the jukebox to delete.")
        return
    }

    println("\n--- SELECT A SONG TO DELETE ---")
    songs.forEachIndexed { index, song ->
        println("${index + 1}. ${song.title} - ${song.artist}")
    }

    print("\nEnter song number to delete: ")
    val input = readLine()?.trim() ?: ""
    val songNum = input.toIntOrNull()

    if (songNum == null || songNum < 1 || songNum > songs.size) {
        println("Invalid song number.")
        return
    }

    if (jukebox.deleteSong(songNum - 1)) {
        println("\nSong deleted successfully!")
    } else {
        println("\nFailed to delete song.")
    }
}

fun updateSong(jukebox: Jukebox) {
    val songs = jukebox.getAllSongs()
    if (songs.isEmpty()) {
        println("\nNo songs in the jukebox to update.")
        return
    }

    println("\n--- SELECT A SONG TO UPDATE ---")
    songs.forEachIndexed { index, song ->
        println("${index + 1}. ${song.title} - ${song.artist}")
    }

    print("\nEnter song number to update: ")
    val input = readLine()?.trim() ?: ""
    val songNum = input.toIntOrNull()

    if (songNum == null || songNum < 1 || songNum > songs.size) {
        println("Invalid song number.")
        return
    }

    val oldSong = jukebox.getSong(songNum - 1)
    if (oldSong == null) {
        println("Failed to retrieve song.")
        return
    }

    println("\n--- UPDATE SONG (Press Enter to keep current value) ---")

    print("Enter title [${oldSong.title}]: ")
    val title = readLine()?.trim()?.ifBlank { oldSong.title } ?: oldSong.title

    print("Enter artist [${oldSong.artist}]: ")
    val artist = readLine()?.trim()?.ifBlank { oldSong.artist } ?: oldSong.artist

    print("Enter album [${oldSong.album}]: ")
    val album = readLine()?.trim()?.ifBlank { oldSong.album } ?: oldSong.album

    print("Enter year [${oldSong.year}]: ")
    val yearInput = readLine()?.trim()
    val year = if (yearInput.isNullOrBlank()) oldSong.year else yearInput.toIntOrNull() ?: oldSong.year

    print("Enter comments [${oldSong.comments}]: ")
    val comments = readLine()?.trim()?.ifBlank { oldSong.comments } ?: oldSong.comments

    print("Enter length in seconds [${oldSong.lengthInSeconds}]: ")
    val lengthInput = readLine()?.trim()
    val length = if (lengthInput.isNullOrBlank()) oldSong.lengthInSeconds else lengthInput.toIntOrNull() ?: oldSong.lengthInSeconds

    val updatedSong = Song(title, artist, album, year, comments, length)
    if (jukebox.updateSong(songNum - 1, updatedSong)) {
        println("\nSong updated successfully!")
    } else {
        println("\nFailed to update song.")
    }
}
