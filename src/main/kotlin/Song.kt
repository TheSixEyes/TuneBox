/************************************************************
Name: Taylor Bethke
Date: 10/1/2025
Assignment: Jukebox and Song Classes
Class Number: 217
Description: Song class to represent a song with title, artist, and duration
 ***********************************************************/

/**
 * Song class to store information about a particular song
 */
class Song(
    var title: String = "",
    var artist: String = "",
    var album: String = "",
    var year: Int = 0,
    var comments: String = "",
    var lengthInSeconds: Int = 0
) {
    /**
     * Converts the Song object to a tab-delimited string for file storage
     */
    fun toTabDelimitedString(): String {
        return "$title\t$artist\t$album\t$year\t$comments\t$lengthInSeconds"
    }

    /**
     * Returns a formatted string representation of the song
     */
    override fun toString(): String {
        return "Title: $title | Artist: $artist | Album: $album | Year: $year | Length: ${lengthInSeconds}s | Comments: $comments"
    }

    companion object {
        /**
         * Creates a Song object from a tab-delimited string
         */
        fun fromTabDelimitedString(line: String): Song? {
            return try {
                val parts = line.split("\t")
                if (parts.size >= 6) {
                    Song(
                        title = parts[0].trim(),
                        artist = parts[1].trim(),
                        album = parts[2].trim(),
                        year = parts[3].trim().toInt(),
                        comments = parts[4].trim(),
                        lengthInSeconds = parts[5].trim().toInt()
                    )
                } else {
                    null
                }
            } catch (e: Exception) {
                null
            }
        }
    }
}

