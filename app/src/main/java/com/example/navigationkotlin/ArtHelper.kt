package com.example.navigationkotlin
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ArtHelper (context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY,
                $COL_ARTIST TEXT,
                $COL_PAINTING TEXT,
                $COL_DESCRIPTION TEXT
            )
        """.trimIndent()
        db.execSQL(createTableQuery)

        insertArtwork(db, 1, "Ivan Ivanovich Shishkin", "Morning in the pine forest", "A pine forest, through the centuries-old trees of which the first morning rays of the sun are scattered.")
        insertArtwork(db, 2, "Ivan Konstantinovich Aivazovsky", "The ninth shaft", "The sea after a strong night storm and the shipwrecked people.")
        insertArtwork(db, 3, "Vladimir Lukich Borovikovsky", "Portrait of Maria Lopukhina", "Daughter of Count I.A. Tolstoy, sister of F.I. Tolstoy, an American")
    }

    private fun insertArtwork(db: SQLiteDatabase, id: Int, artist: String, painting: String, description: String) {
        val values = ContentValues().apply {
            put(COL_ID, id)
            put(COL_ARTIST, artist)
            put(COL_PAINTING, painting)
            put(COL_DESCRIPTION, description)
        }
        db.insert(TABLE_NAME, null, values)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun getArtworkById(id: Int): ArtistsWorks? {
        val db = readableDatabase
        val cursor: Cursor = db.query(TABLE_NAME,
            arrayOf(COL_ID, COL_ARTIST, COL_PAINTING, COL_DESCRIPTION),
            "$COL_ID = ?",
            arrayOf(id.toString()), null, null, null)

        val artwork: ArtistsWorks? = null
        cursor.close()
        return artwork
    }

    companion object {
        private const val DATABASE_NAME = "artworks.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "artworks"
        private const val COL_ID = "id"
        private const val COL_ARTIST = "artist"
        private const val COL_PAINTING = "painting"
        private const val COL_DESCRIPTION = "description"
    }
}