/************************************************************
Name: Taylor Bethke
Date: 10/1/2025
Assignment: Jukebox and Song Classes
Class Number: 217
Description: Jukebox class to manage a collection of Song objects
***********************************************************/
/**
 * Jukebox class to manage a collection of Song objects
 */
class Jukebox {
    private val songs = mutableListOf<Song>()

    /**
     * Adds a song to the jukebox
     */
    fun addSong(song: Song): Boolean {
        songs.add(song)
        return true
    }

    /**
     * Deletes a song at the specified index
     * Returns true if successful, false if index is invalid
     */
    fun deleteSong(index: Int): Boolean {
        return if (index in 0 until songs.size) {
            songs.removeAt(index)
            true
        } else {
            false
        }
    }

    /**
     * Updates a song at the specified index
     * Returns true if successful, false if index is invalid
     */
    fun updateSong(index: Int, updatedSong: Song): Boolean {
        return if (index in 0 until songs.size) {
            songs[index] = updatedSong
            true
        } else {
            false
        }
    }

    /**
     * Gets a song at the specified index
     * Returns the song or null if index is invalid
     */
    fun getSong(index: Int): Song? {
        return if (index in 0 until songs.size) {
            songs[index]
        } else {
            null
        }
    }

    /**
     * Returns all songs in the jukebox
     */
    fun getAllSongs(): List<Song> {
        return songs.toList()
    }

    /**
     * Returns songs longer than the specified duration
     */
    fun getSongsLongerThan(seconds: Int): List<Song> {
        return songs.filter { it.lengthInSeconds > seconds }
    }

    /**
     * Returns songs by a specific artist
     */
    fun getSongsByArtist(artist: String): List<Song> {
        return songs.filter { it.artist.equals(artist, ignoreCase = true) }
    }

    /**
     * Returns the number of songs in the jukebox
     */
    fun getSongCount(): Int {
        return songs.size
    }

    /**
     * Clears all songs from the jukebox
     */
    fun clear() {
        songs.clear()
    }
}

