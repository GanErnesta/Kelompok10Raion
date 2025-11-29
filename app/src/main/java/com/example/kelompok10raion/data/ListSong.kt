package com.example.kelompok10raion.data

import com.example.kelompok10raion.R

data class Song(
    val id: Int,
    val title: String,
    val artist: String,
    val image: Int,
    val genre: String,
    val duration: String,
    val description: String
)

object SongData {

    val happySongs = listOf(
        Song(
            id = 1,
            title = "Peaches (feat. Daniel Caesar & GIVĒON)",
            artist = "Justin Bieber, Daniel Caesar, GIVĒON",
            image = R.drawable.peaches,
            genre = "Pop",
            duration = "3:18",
            description = "Lagu bernuansa cerah dengan beat santai yang membawa mood positif dan vibes musim panas."
        ),
        Song(
            id = 2,
            title = "Lights Down Low (feat. Waka Flocka Flame)",
            artist = "MAEJOR, Waka Flocka Flame",
            image = R.drawable.lightsdownlow,
            genre = "R&B",
            duration = "3:50",
            description = "R&B bernuansa hangat yang bikin suasana terasa lebih romantis dan tenang."
        ),
        Song(
            id = 3,
            title = "ONLY",
            artist = "LeeHi",
            image = R.drawable.only,
            genre = "K-R&B",
            duration = "3:23",
            description = "Lagu cinta yang lembut dan manis dengan vokal khas LeeHi yang menenangkan."
        ),
        Song(
            id = 4,
            title = "Espresso",
            artist = "Sabrina Carpenter",
            image = R.drawable.espresso,
            genre = "Pop",
            duration = "2:55",
            description = "Lagu enerjik dan catchy dengan vibe cheerful yang bikin mood naik."
        ),
        Song(
            id = 5,
            title = "Glue Song",
            artist = "beabadoobee",
            image = R.drawable.glue,
            genre = "Indie Pop",
            duration = "2:17",
            description = "Lagu manis dan sederhana yang cocok untuk menemani perasaan jatuh cinta."
        ),
        Song(
            id = 6,
            title = "Baby",
            artist = "Justin Bieber, Ludacris",
            image = R.drawable.baby,
            genre = "Pop",
            duration = "3:36",
            description = "Pop ikonik bernuansa ceria yang membawa nostalgia dan energi positif."
        ),
        Song(
            id = 7,
            title = "No Pole",
            artist = "Don Toliver",
            image = R.drawable.nopole,
            genre = "Hip-Hop",
            duration = "2:35",
            description = "Beat yang groovy dengan nuansa santai, cocok untuk memulai hari dengan mood baik."
        ),
    )

    val sadSongs = listOf(
        Song(
            id = 8,
            title = "SLOW DANCING IN THE DARK",
            artist = "Joji",
            image = R.drawable.slowdancing,
            genre = "Alternative",
            duration = "3:29",
            description = "Lagu emosional dengan suasana gelap dan lirik yang melukiskan patah hati mendalam."
        ),
        Song(
            id = 9,
            title = "Location Unknown (feat. BEKA) - Brooklyn Session",
            artist = "HONNE, BEKA",
            image = R.drawable.locationunknown,
            genre = "Indie",
            duration = "4:32",
            description = "Melodi lembut yang membawa rasa rindu mendalam dan kehilangan."
        ),
        Song(
            id = 10,
            title = "Million Years Ago",
            artist = "Adele",
            image = R.drawable.millionyearsago,
            genre = "Pop Ballad",
            duration = "3:47",
            description = "Balada emosional yang bercerita tentang penyesalan dan kerinduan akan masa lalu."
        ),
        Song(
            id = 11,
            title = "Too Good to Say Goodbye",
            artist = "Bruno Mars",
            image = R.drawable.toogoodtosaygoodbye,
            genre = "Soul",
            duration = "4:12",
            description = "Sebuah lagu penuh perasaan tentang sulitnya melepas seseorang yang dicintai."
        ),
        Song(
            id = 12,
            title = "On Bended Knee",
            artist = "Boyz II Men",
            image = R.drawable.onbendedknee,
            genre = "R&B",
            duration = "5:29",
            description = "R&B klasik dengan penjiwaan kuat tentang memohon kesempatan kedua."
        ),
        Song(
            id = 13,
            title = "All I Ask",
            artist = "Adele",
            image = R.drawable.alliask,
            genre = "Pop Ballad",
            duration = "4:32",
            description = "Balada sedih yang menggambarkan perpisahan terakhir dengan penuh rasa sakit."
        ),
        Song(
            id = 14,
            title = "Don't You Remember",
            artist = "Adele",
            image = R.drawable.dontyouremember,
            genre = "Pop Ballad",
            duration = "4:03",
            description = "Lagu yang penuh keputusasaan tentang berharap seseorang masih mengingat cinta lama."
        ),
        Song(
            id = 15,
            title = "Glimpse of Us",
            artist = "Joji",
            image = R.drawable.glimpseofus,
            genre = "Alternative",
            duration = "3:53",
            description = "Lagu penuh rasa sakit tentang tidak bisa move on dari seseorang yang pernah berarti."
        ),
        Song(
            id = 16,
            title = "Almost Is Never Enough",
            artist = "Ariana Grande, Nathan Sykes",
            image = R.drawable.almostisneverenough,
            genre = "Pop Ballad",
            duration = "3:47",
            description = "Duet emosional yang menggambarkan hubungan yang hampir berhasil tetapi gagal."
        ),
        Song(
            id = 17,
            title = "Streetcar",
            artist = "Daniel Caesar",
            image = R.drawable.streetcar,
            genre = "R&B",
            duration = "3:33",
            description = "Lagu melankolis yang tenang, penuh refleksi dan kesedihan mendalam."
        ),
        Song(
            id = 18,
            title = "exile (feat. Bon Iver)",
            artist = "Taylor Swift, Bon Iver",
            image = R.drawable.exile,
            genre = "Indie Folk",
            duration = "4:45",
            description = "Duet sendu yang menggambarkan perasaan asing dalam hubungan yang sudah hancur."
        )
    )

    fun getSongById(id: Int): Song? {
        return (happySongs + sadSongs).find { it.id == id }
    }
}
