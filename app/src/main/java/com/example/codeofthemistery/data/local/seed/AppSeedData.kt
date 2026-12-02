package com.example.codeofthemistery.data.local.seed

import com.example.codeofthemistery.data.local.entity.AchievementEntity
import com.example.codeofthemistery.data.local.entity.ChapterProgressEntity
import com.example.codeofthemistery.data.local.entity.ItemEntity
import com.example.codeofthemistery.data.local.entity.RewardCatalogEntity
import com.example.codeofthemistery.data.local.entity.UserAchievementEntity
import com.example.codeofthemistery.data.local.entity.UserEntity
import com.example.codeofthemistery.data.local.entity.UserItemEntity
import com.example.codeofthemistery.domain.model.AlignmentChoice
import com.example.codeofthemistery.domain.model.BackgroundKey
import com.example.codeofthemistery.domain.model.BranchOption
import com.example.codeofthemistery.domain.model.ChapterScript
import com.example.codeofthemistery.domain.model.ChapterStatus
import com.example.codeofthemistery.domain.model.ClueDefinition
import com.example.codeofthemistery.domain.model.CodeValidationRule
import com.example.codeofthemistery.domain.model.EnemyAnimState
import com.example.codeofthemistery.domain.model.EnemyType
import com.example.codeofthemistery.domain.model.HelpMateriInfo
import com.example.codeofthemistery.domain.model.HeroAnimState
import com.example.codeofthemistery.domain.model.PortraitKey
import com.example.codeofthemistery.domain.model.SceneStep

/**
 * Provides initial catalogs, chapter scripts (Ch. 1–3 playable, Ch. 4–7 locked roadmap),
 * and new user default seeding data.
 */
object AppSeedData {

    data class ChapterMeta(
        val id: Int,
        val title: String,
        val subtitle: String,
        val topicLabel: String,
        val isPlayable: Boolean,
        val rewardXp: Int,
        val rewardPoints: Int
    )

    val chaptersMeta = listOf(
        ChapterMeta(
            id = 1,
            title = "Chapter I : Mastering Logic, Surviving Syntax",
            subtitle = "Perkenalan kepada bahasa pemrograman Python",
            topicLabel = "Variabel & Tipe Data",
            isPlayable = true,
            rewardXp = 500,
            rewardPoints = 500
        ),
        ChapterMeta(
            id = 2,
            title = "Chapter II : Branching Protocol",
            subtitle = "Menembus firewall menggunakan percabangan if/elif/else",
            topicLabel = "Kondisi & Logika",
            isPlayable = true,
            rewardXp = 650,
            rewardPoints = 800
        ),
        ChapterMeta(
            id = 3,
            title = "Chapter III : Looping the Anomaly",
            subtitle = "Boss Battle melawan Armored Golem dengan perulangan & fungsi",
            topicLabel = "Loop & Fungsi Boss",
            isPlayable = true,
            rewardXp = 900,
            rewardPoints = 1200
        ),
        ChapterMeta(
            id = 4,
            title = "Chapter IV : The Memory Vault",
            subtitle = "Mengelola List dan Dictionary untuk memulihkan arsip kota",
            topicLabel = "List & Dictionary",
            isPlayable = true,
            rewardXp = 1000,
            rewardPoints = 1500
        ),
        ChapterMeta(
            id = 5,
            title = "Chapter V : Modular Echoes",
            subtitle = "Memecah kode besar menjadi modul yang bersih",
            topicLabel = "Functions & Modules",
            isPlayable = false,
            rewardXp = 1200,
            rewardPoints = 1800
        ),
        ChapterMeta(
            id = 6,
            title = "Chapter VI : Object Awakening",
            subtitle = "Membangun Blueprint Class dan Object di dunia nyata",
            topicLabel = "OOP Basics",
            isPlayable = true,
            rewardXp = 1500,
            rewardPoints = 2200
        ),
        ChapterMeta(
            id = 7,
            title = "Chapter VII : The Final Kernel",
            subtitle = "Pertarungan puncak algoritma menghadapi sumber Runtime Error",
            topicLabel = "Algorithm Boss",
            isPlayable = true,
            rewardXp = 2500,
            rewardPoints = 3500
        )
    )

    val itemsCatalog = listOf(
        ItemEntity(
            id = "item_laptop",
            name = "Laptop",
            description = "Terminal portabel utama The Mystery Coder. Membuka editor MAIN.PY dan menyediakan Hint saat menghadapi bug.",
            statLabel = "DEFAULT ITEM",
            type = "EQUIPMENT",
            rarity = "COMMON",
            canUnequip = false
        ),
        ItemEntity(
            id = "item_firewall_shield",
            name = "Firewall Shield",
            description = "Perisai enkripsi pasif yang menahan kesalahan logika pertama di setiap chapter dan meredam serangan Boss.",
            statLabel = "Def +120",
            type = "EQUIPMENT",
            rarity = "RARE",
            canUnequip = true
        ),
        ItemEntity(
            id = "item_syntax_potion",
            name = "Syntax Potion",
            description = "Restore core vitality. Cairan abstraksi tingkat tinggi yang menambal runtime error dan memulihkan +4 HP saat battle.",
            statLabel = "HP +4",
            type = "CONSUMABLE",
            rarity = "COMMON",
            canUnequip = true
        ),
        ItemEntity(
            id = "item_debugger_visor",
            name = "Debugger Visor",
            description = "Kacamata pemindai sintaks dari Loot Box langka. Memberikan tambahan +15% bonus XP saat menyelesaikan chapter.",
            statLabel = "XP +15%",
            type = "EQUIPMENT",
            rarity = "RARE",
            canUnequip = true
        ),
        ItemEntity(
            id = "item_overclock_core",
            name = "Overclock Core",
            description = "Inti prosesor epik dari Boss Battle sempurna. Memberikan bonus +250 Poin tambahan tiap misi selesai.",
            statLabel = "PTS +250",
            type = "EQUIPMENT",
            rarity = "EPIC",
            canUnequip = true
        )
    )

    val achievementsCatalog = listOf(
        AchievementEntity(
            id = "ach_var_1",
            title = "Variable Explorer 1",
            description = "Berhasil mengeksekusi 2 tantangan kode Python di dalam editor MAIN.PY.",
            rewardXp = 150,
            targetCount = 2,
            iconKey = "explore"
        ),
        AchievementEntity(
            id = "ach_var_2",
            title = "Variable Explorer 2",
            description = "Menyelesaikan 4 tantangan kode Python dari Chapter 1 hingga 3.",
            rewardXp = 250,
            targetCount = 4,
            iconKey = "code"
        ),
        AchievementEntity(
            id = "ach_bug_hunter",
            title = "Bug Hunter",
            description = "Menyelesaikan sebuah chapter dengan sisa HP minimal 5/6.",
            rewardXp = 200,
            targetCount = 1,
            iconKey = "bug"
        ),
        AchievementEntity(
            id = "ach_algo_wizard",
            title = "Algorithm Wizard",
            description = "Menaklukkan tantangan percabangan & loop mulai dari Chapter 2.",
            rewardXp = 300,
            targetCount = 2,
            iconKey = "wizard"
        ),
        AchievementEntity(
            id = "ach_first_redeem",
            title = "Reward Hunter",
            description = "Menukarkan poin pertama kali di Milestone Reward Center.",
            rewardXp = 100,
            targetCount = 1,
            iconKey = "redeem"
        )
    )

    val rewardsCatalog = listOf(
        RewardCatalogEntity(
            id = "rew_tokopedia",
            title = "Tokopedia Rp50k Voucher",
            partner = "tokopedia",
            description = "Belanja apapun di Tokopedia dengan voucher ini.",
            costPoints = 7000,
            stockRemaining = null
        ),
        RewardCatalogEntity(
            id = "rew_shopee",
            title = "Shopee Rp70k Voucher",
            partner = "shopee",
            description = "Belanja apapun di Shopee dengan voucher ini.",
            costPoints = 10000,
            stockRemaining = null
        ),
        RewardCatalogEntity(
            id = "rew_dana",
            title = "Dana Rp50k",
            partner = "dana",
            description = "Saldo e-wallet Dana langsung untuk kebutuhan harianmu.",
            costPoints = 10000,
            stockRemaining = null
        ),
        RewardCatalogEntity(
            id = "rew_copilot",
            title = "GitHub Copilot (1 Bulan)",
            partner = "copilot",
            description = "Biarkan AI membantu generate boilerplate, kamu fokus di arsitektur & debugging.",
            costPoints = 40000,
            stockRemaining = 8
        ),
        RewardCatalogEntity(
            id = "rew_chatgpt",
            title = "ChatGPT Plus (1 Bulan)",
            partner = "chatgpt",
            description = "Akses model cepat untuk belajar, review kode, dan riset sistem.",
            costPoints = 55000,
            stockRemaining = 4
        )
    )

    fun defaultProgressForNewUser(userId: String, now: Long = System.currentTimeMillis()): List<ChapterProgressEntity> =
        chaptersMeta.map { ch ->
            val status = if (ch.id == 1) ChapterStatus.UNLOCKED.name else ChapterStatus.LOCKED.name
            ChapterProgressEntity(
                userId = userId,
                chapterId = ch.id,
                status = status,
                bestHpRemaining = 0,
                questionsAnswered = 0,
                updatedAt = now
            )
        }

    fun defaultItemsForNewUser(userId: String): List<UserItemEntity> = listOf(
        UserItemEntity(userId = userId, itemId = "item_laptop", quantity = 1, equippedSlot = 1, isUnlocked = true),
        UserItemEntity(userId = userId, itemId = "item_firewall_shield", quantity = 0, equippedSlot = null, isUnlocked = false),
        UserItemEntity(userId = userId, itemId = "item_syntax_potion", quantity = 1, equippedSlot = null, isUnlocked = true),
        UserItemEntity(userId = userId, itemId = "item_debugger_visor", quantity = 0, equippedSlot = null, isUnlocked = false),
        UserItemEntity(userId = userId, itemId = "item_overclock_core", quantity = 0, equippedSlot = null, isUnlocked = false)
    )

    fun defaultAchievementsForUser(userId: String): List<UserAchievementEntity> =
        achievementsCatalog.map { ach ->
            UserAchievementEntity(
                userId = userId,
                achievementId = ach.id,
                currentCount = 0,
                isUnlocked = false,
                unlockedAt = null
            )
        }

    fun getChapterScript(chapterId: Int): ChapterScript = when (chapterId) {
        1 -> chapter1Script
        2 -> Chapter2Script.script
        3 -> chapter3Script
        4 -> Chapter4Script.script
        6 -> chapter6Script
        7 -> chapter7Script
        else -> chapter1Script
    }

    private val chapter1Script = ChapterScript(
        chapterId = 1,
        title = "Chapter 1",
        subtitle = "Mastering Logic, Surviving Syntax",
        rewardXp = 500,
        rewardPoints = 500,
        cliffhangerText = "Di kejauhan, gerbang kereta bawah tanah Subway Station 05 berbunyi nyaring. Lampu alarm merah menyala — ratusan Rogue Drone mengudara, sementara siluet Vex terlihat menuruni eskalator gelap...",
        steps = listOf(
            // ACT 1: ANOMALY OPENING & MICRO-LESSON 1
            SceneStep.NarrationStep(
                id = "c1_s1",
                speaker = "NARATOR",
                text = "The Great Runtime Error! Pada tahun 2026, langit terbelah bagai monitor yang gagal merender realitas, menumpahkan aliran kode hexadecimal 0xDEADCODE ke seluruh penjuru kota.",
                backgroundKey = BackgroundKey.STORY_ERROR,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE
            ),
            SceneStep.NarrationStep(
                id = "c1_s2",
                speaker = "PROTAGONIS",
                portrait = PortraitKey.HERO,
                text = "AAH, DIMANA AKU SEKARANG!? Kenapa papan neon Dokja Supermarket berkedip menuliskan ERROR_LOGIC_KERNEL_FAILURE?!",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                heroAnim = HeroAnimState.RUN,
                enemyType = EnemyType.NONE
            ),
            SceneStep.NarrationStep(
                id = "c1_s3_aria",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                text = "Sinkronisasi berhasil! Halo, aku ARIA, asisten runtime-mu. Status identitasmu di jaringan saat ini masih <undefined> — sistem keamanan akan menganggapmu bug jika dibiarkan!",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE,
                systemBubbleText = "Peringatan Sistem: Entitas <undefined> terdeteksi di Distrik 01!"
            ),
            SceneStep.NarrationStep(
                id = "c1_s4_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • VARIABEL & TIPE DATA",
                text = "Di Python, variabel dibuat dengan format nama = nilai. Gunakan tanda kutip untuk teks/String (\"Coder\"), angka murni untuk Integer (6), huruf awal kapital untuk Boolean (True/False), dan # untuk komentar catatan!",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE,
                unlockClue = ClueDefinition(
                    id = "clue_ch1_vars",
                    chapterId = 1,
                    title = "Variabel & Tipe Data Dasar Python",
                    content = "Format: nama_variabel = nilai\n• str: teks bertanda kutip, mis. \"Coder\"\n• int: bilangan bulat tanpa kutip, mis. 6\n• float: desimal, mis. 3.5\n• bool: True atau False (awal kapital)\n• #: komentar (diabaikan saat eksekusi)"
                )
            ),
            SceneStep.CodeBattleStep(
                id = "c1_c1",
                title = "Inisialisasi Identitas Coder (MAIN.PY)",
                lessonSummary = "Lengkapi slot ____ agar variabel nama bertipe String, HP bernilai angka 6 (Integer), lalu jalankan terminal untuk mendaftarkan identitasmu.",
                starterCode = """
                    # Inisialisasi identitas The Mystery Coder
                    nama = ____
                    HP = ____
                    aktif = True

                    print("Coder:", nama)
                    print("HP:", HP)
                """.trimIndent(),
                codeChips = listOf("\"Coder\"", "6", "\"6\"", "True", "undefined"),
                hintText = "Isi slot pertama dengan teks berkutip seperti \"Coder\" atau namamu, lalu isi HP dengan angka 6 tanpa kutip.",
                helpMateri = HelpMateriInfo(
                    title = "Variabel, String, Integer & print()",
                    summary = "String wajib diapit tanda kutip ganda/tunggal, sedangkan angka bulat (Integer) ditulis langsung tanpa kutip. Gunakan print(...) untuk mencetak hasil ke terminal.",
                    codeExample = "nama = \"Dokja\"\nHP = 6\nprint(\"Coder:\", nama)"
                ),
                validationRule = CodeValidationRule(
                    nonEmptyStringVars = listOf("nama"),
                    expectedVars = mapOf("HP" to 6),
                    minStdoutLines = 2
                ),
                showAriaCompanion = true,
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.NONE,
                isBoss = false
            ),

            // ACT 2: BRANCHING ENCOUNTER WITH VEX ("NULL")
            SceneStep.NarrationStep(
                id = "c1_s5_vex",
                speaker = "VEX (\"Null\")",
                portrait = PortraitKey.VEX,
                showAriaCompanion = true,
                text = "Oh? Ada orang lain yang laptop-nya ikut bangkit? Jangan buang waktu menambal kota penuh spaghetti code ini. Satu-satunya jalan adalah menghapus kernel dan me-reset dunia dari nol (Purge)!",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.VEX,
                enemyAnim = EnemyAnimState.IDLE,
                systemBubbleText = "Pertemuan Rival: Vex (\"Null\") menunggumu di jalanan."
            ),
            SceneStep.BranchChoiceStep(
                id = "c1_branch_vex",
                speaker = "VEX (\"Null\")",
                portrait = PortraitKey.VEX,
                showAriaCompanion = true,
                prompt = "ARIA memperingatkan bahwa hard reset akan menghapus seluruh ingatan warga di buffer kota. Bagaimana sikapmu terhadap Vex?",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.VEX,
                options = listOf(
                    BranchOption(
                        id = "opt_patch_defend",
                        label = "Aku akan memperbaiki bug ini tanpa mengorbankan siapa pun!",
                        alignment = AlignmentChoice.PATCH,
                        replySpeaker = "ARIA",
                        replyPortrait = PortraitKey.ARIA,
                        replyText = "Pilihan berani! Saat Vex mundur, aku berhasil memindai jejak kode miliknya — kelemahan armor Stone Golem dan Secret Clue tersimpan di Codex!",
                        consequenceBadge = "+1 PATCH • SECRET CLUE • KELEMAHAN BOSS",
                        unlockClue = ClueDefinition(
                            id = "clue_ch1_secret_comments",
                            chapterId = 1,
                            title = "[Secret Clue] Jejak Kernel & Overdrive 150",
                            content = "Catatan tersembunyi di komentar (#): Arsitek sistem mengizinkan total_power ditingkatkan ke 150 (Overdrive) saat menghadapi Boss Golem di Distrik 01!"
                        ),
                        weakensBoss = true
                    ),
                    BranchOption(
                        id = "opt_purge_power",
                        label = "Tunjukkan di mana Null Kernel berada, aku butuh kekuatan cepat!",
                        alignment = AlignmentChoice.PURGE,
                        replySpeaker = "VEX (\"Null\")",
                        replyPortrait = PortraitKey.VEX,
                        replyText = "Hah, akhirnya seseorang yang realistis. Ambil Overclock Fragment ini (+15 FORCE). Tunjukkan kalau kau sanggup bertahan melawan penjaga Distrik 01!",
                        consequenceBadge = "+1 PURGE • +15 FORCE AWAL",
                        bonusForce = 15,
                        weakensBoss = false
                    ),
                    BranchOption(
                        id = "opt_patch_analyze",
                        label = "Berikan satu bukti kenapa kode dunia ini tidak bisa di-debug.",
                        alignment = AlignmentChoice.PATCH,
                        replySpeaker = "VEX (\"Null\")",
                        replyPortrait = PortraitKey.VEX,
                        replyText = "Keras kepala... Baca saja log komentar tersembunyi itu kalau kau memang bisa membuktikan teorimu. Sampai jumpa di sektor berikutnya!",
                        consequenceBadge = "+1 PATCH • SECRET CLUE • KELEMAHAN BOSS",
                        unlockClue = ClueDefinition(
                            id = "clue_ch1_secret_comments",
                            chapterId = 1,
                            title = "[Secret Clue] Jejak Kernel & Overdrive 150",
                            content = "Catatan tersembunyi di komentar (#): Arsitek sistem mengizinkan total_power ditingkatkan ke 150 (Overdrive) saat menghadapi Boss Golem di Distrik 01!"
                        ),
                        weakensBoss = true
                    )
                )
            ),

            // ACT 3: PRE-BATTLE MICRO-LESSON & SKIRMISH VS SYNTAX SLIME (60 HP)
            SceneStep.NarrationStep(
                id = "c1_s6_slime_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • CASE-SENSITIVE & PEMDAS",
                text = "Awas, Syntax Slime muncul! Sebelum menyerang, ingat dua aturan penting Python: (1) Boolean WAJIB huruf awal kapital (`True`/`False`, bukan `true`/`false`). (2) Perkalian `*` selalu dihitung lebih dulu sebelum penjumlahan `+`!",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.SLIME,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 60,
                enemyName = "Syntax Slime",
                systemBubbleText = "Anomali Mendekat: Syntax Slime (60 HP) muncul dari selokan!"
            ),
            SceneStep.BugHuntStep(
                id = "c1_bughunt_slime",
                title = "Bug Hunt • Hancurkan Pertahanan Slime",
                lessonSummary = "Temukan dan ketuk 1 baris kode Python yang menyebabkan error agar tebasan logika mengenai Syntax Slime (-35 HP)!",
                helpMateri = HelpMateriInfo(
                    title = "Aturan Huruf Kapital (Case-Sensitive)",
                    summary = "Python membedakan huruf besar dan kecil. Nilai logika Boolean hanya sah bila ditulis True atau False dengan huruf awal kapital.",
                    codeExample = "is_ready = True   # Benar\nis_ready = true   # NameError!"
                ),
                codeLines = listOf(
                    "# Status awal pertahanan",
                    "shield_level = 2",
                    "hero_name = \"Mystery Coder\"",
                    "is_ready = true",
                    "print(hero_name, shield_level)"
                ),
                bugLineIndex = 3,
                explanation = "Baris 4 salah karena menulis `true` huruf kecil. Di Python, Boolean wajib diawali huruf kapital: `True`!",
                damageToEnemy = 35,
                enemyMaxHp = 60,
                enemyName = "Syntax Slime",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.SLIME,
                showAriaCompanion = true,
                isBoss = false
            ),
            SceneStep.QuizBattleStep(
                id = "c1_predict_slime",
                title = "Predict Output • Finisher Slime",
                prompt = "Tebak hasil output terminal berikut untuk melepaskan tebasan penutup melawan Syntax Slime (-25 HP):",
                codeSnippet = "x = 10\ny = 3\nprint(x + y * 2)",
                options = listOf("26", "16", "20", "Error"),
                correctIndex = 1,
                explanation = "Sesuai prioritas operator (PEMDAS), perkalian `3 * 2` (= 6) dieksekusi lebih dulu sebelum `10 + 6` = `16`.",
                helpMateri = HelpMateriInfo(
                    title = "Prioritas Operator Matematika",
                    summary = "Perkalian (*) dan pembagian (/) selalu diproses terlebih dahulu dibanding penjumlahan (+) dan pengurangan (-), kecuali diberi tanda kurung ().",
                    codeExample = "print(10 + 3 * 2)    # 16\nprint((10 + 3) * 2)  # 26"
                ),
                damageToEnemy = 25,
                enemyMaxHp = 60,
                enemyName = "Syntax Slime",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.SLIME,
                showAriaCompanion = true,
                isBoss = false
            ),

            // ACT 4: BOSS BRIEFING & MULTI-PHASE BOSS BATTLE VS STONE GOLEM (120 HP)
            SceneStep.NarrationStep(
                id = "c1_s7_boss_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI BOSS • PERCABANGAN IF & OPERATOR",
                text = "Hati-hati! Boss Stone Golem memiliki perisai energi (`shields_active = True`). Gunakan pernyataan `if kondisi:` (akhiri dengan `:`, beri 4 spasi menjorok di baris dalamnya). Gunakan `>` untuk 'lebih dari' dan `==` untuk membandingkan kesamaan!",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.GOLEM,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 120,
                enemyName = "Stone Golem",
                systemBubbleText = "<MAIN SCENARIO #1: DECRYPTION BATTLE> Musuh: Stone Golem (120 HP)",
                unlockClue = ClueDefinition(
                    id = "clue_ch1_ops_if",
                    chapterId = 1,
                    title = "Percabangan if & Operator Perbandingan",
                    content = "Struktur if:\nif kondisi:\n    aksi_menjorok_4_spasi\n\nOperator: > (lebih dari), < (kurang dari), == (sama dengan), != (tidak sama)."
                )
            ),
            SceneStep.CodeChipsStep(
                id = "c1_boss_phase1",
                title = "Boss Fase 1 • Retakkan Perisai Golem",
                lessonSummary = "Pilih 2 Code Chips untuk melengkapi syarat pengecekan energi terminal lebih dari 50 DAN perisai sedang aktif (-60 HP Boss).",
                helpMateri = HelpMateriInfo(
                    title = "Operator Perbandingan & and",
                    summary = "Gunakan `>` untuk mengecek lebih besar, dan `==` (dua sama dengan) untuk mengecek apakah dua nilai sama — jangan tertukar dengan `=` pengisian variabel!",
                    codeExample = "if energy > 50 and shields_active == True:\n    print(\"Perisai Terdeteksi!\")"
                ),
                templateSegments = listOf("if energy ", " 50 and shields_active ", " True:"),
                chipOptions = listOf(">", "==", "<", "=", ">=", "!="),
                expectedChipsInOrder = listOf(">", "=="),
                explanation = "Operator `>` mengecek apakah energy lebih dari 50, dan `==` membandingkan apakah shields_active bernilai True!",
                damageToEnemy = 60,
                enemyMaxHp = 120,
                enemyName = "Stone Golem",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.GOLEM,
                showAriaCompanion = true,
                isBoss = true
            ),
            SceneStep.CodeBattleStep(
                id = "c1_boss_phase2",
                title = "Boss Fase 2 • Decryption Finisher (MAIN.PY)",
                lessonSummary = "Perisai Golem sudah retak! Lengkapi 3 slot ____ pada blok if untuk menonaktifkan shields_active (False) dan mengatur total_power = 100 (atau 150 jika Secret Clue terbuka)!",
                starterCode = """
                    # Status energi & perisai Golem
                    energy = 70
                    shields_active = True
                    total_power = 0

                    # Turunkan perisai jika energy > 50
                    if energy ____ 50:
                        shields_active = ____
                        total_power = ____

                    print("Power:", total_power)
                """.trimIndent(),
                codeChips = listOf(">", "False", "100", "150", "True", "=="),
                hintText = "Isi kondisi dengan >, ubah shields_active = False, lalu isi total_power = 100 (atau 150 bila kamu membuka Secret Clue!).",
                helpMateri = HelpMateriInfo(
                    title = "Blok if dan Indentasi 4 Spasi",
                    summary = "Baris di bawah `if kondisi:` wajib menjorok (4 spasi) agar hanya berjalan ketika kondisi benar. Pastikan tidak ada slot `____` yang tertinggal.",
                    codeExample = "if energy > 50:\n    shields_active = False\n    total_power = 100"
                ),
                validationRule = CodeValidationRule(
                    requiredKeywords = listOf("if"),
                    expectedVars = mapOf("shields_active" to false),
                    allowedVarValues = mapOf("total_power" to listOf(100, 150)),
                    expectedStdoutContains = listOf("Power:"),
                    minStdoutLines = 1
                ),
                damageToEnemy = 60,
                enemyMaxHp = 120,
                enemyName = "Stone Golem",
                showAriaCompanion = true,
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.GOLEM,
                isBoss = true
            ),

            // ACT 5: LOOT DROP
            SceneStep.LootClaimStep(
                id = "c1_loot",
                enemyName = "Stone Golem",
                enemyMaxHp = 120,
                message = "Stone Golem berhasil dilumpuhkan! Ketuk peti Cyber Loot di arena — atau tekan tombol di bawah — untuk mengambil inti pertahanan.",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.GOLEM
            )
        )
    )

    private val chapter3Script = ChapterScript(
        chapterId = 3,
        title = "Chapter 3",
        subtitle = "Looping the Anomaly (Boss Battle)",
        rewardXp = 900,
        rewardPoints = 1200,
        steps = listOf(
            SceneStep.NarrationStep(
                id = "c3_s1",
                speaker = "BOSS ALERT",
                text = "Armored Core Golem menjaga Gerbang Kernel! Satu serangan biasa tidak cukup — kamu perlu serangan berulang (`for` loop) dan fungsi (`def`)!",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.GOLEM,
                enemyAnim = EnemyAnimState.IDLE,
                systemBubbleText = "<BOSS BATTLE> Kumpulkan total_hit menggunakan loop & fungsi!",
                unlockClue = ClueDefinition(
                    id = "clue_ch3_loop",
                    chapterId = 3,
                    title = "Perulangan for & Fungsi def",
                    content = "`for i in range(5):` mengulang blok kode 5 kali (i = 0..4).\n`def hitung(x): return x * 2` mendefinisikan fungsi yang mengembalikan nilai."
                )
            ),
            SceneStep.QuizBattleStep(
                id = "c3_q1",
                prompt = "Berapa kali perulangan `for i in range(1, 5):` akan dijalankan oleh Python?",
                options = listOf("3 kali", "4 kali", "5 kali", "6 kali"),
                correctIndex = 1,
                explanation = "`range(1, 5)` menghasilkan angka 1, 2, 3, 4 (berhenti sebelum 5), jadi total 4 kali.",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.GOLEM,
                isBoss = true
            ),
            SceneStep.CodeBattleStep(
                id = "c3_c1",
                title = "Final Boss: Armored Core Golem",
                lessonSummary = "Buat fungsi `calc_combo(base)` yang mengembalikan `base * 2`, lalu jumlahkan ke `total_power` selama 3 kali loop `for`.",
                starterCode = """
                    def calc_combo(base):
                        return base * 2

                    total_power = 0
                    for i in range(3):
                        total_power += calc_combo(25)

                    print("Boss Damage:", total_power)
                """.trimIndent(),
                hintText = "Dengan `calc_combo(25)` mengembalikan 50 dan loop 3 kali, `total_power` akan menjadi `150`.",
                validationRule = CodeValidationRule(
                    requiredKeywords = listOf("def", "for"),
                    expectedVars = mapOf("total_power" to 150),
                    expectedStdoutContains = listOf("Boss Damage:", "150")
                ),
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.GOLEM,
                isBoss = true
            ),
            SceneStep.LootClaimStep(
                id = "c3_loot",
                message = "BOSS KALAH! Gerbang Kernel terbuka! Klaim peti Boss Loot sekarang.",
                backgroundKey = BackgroundKey.DOKJA_STREET,
                enemyType = EnemyType.GOLEM
            )
        )
    )

    private val chapter6Script = ChapterScript(
        chapterId = 6,
        title = "Chapter 6",
        subtitle = "Object Awakening — The Blueprint Citadel",
        rewardXp = 1500,
        rewardPoints = 2200,
        cliffhangerText = "DR. ARKA (tersadar): \"Terima kasih... Kalian sudah menguasai sintaks hingga OOP. Tapi waktu kita hampir habis — The Null Kernel di Chapter 7 tidak bisa dikalahkan dengan satu class saja. Ia berada di Zero-Point Core... dan seluruh kota mulai menghitung mundur menuju SystemExit.\"",
        steps = listOf(
            // ACT 1: KATEDRAL TEMPAT OBJEK DICIPTAKAN & MICRO-LESSON OOP
            SceneStep.NarrationStep(
                id = "c6_s1",
                speaker = "PROTAGONIS",
                portrait = PortraitKey.HERO,
                text = "Semua pohon, bangunan, bahkan perisai di The Blueprint Citadel terlihat seperti sketsa wireframe 3D ungu-putih yang melayang...",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                heroAnim = HeroAnimState.RUN,
                enemyType = EnemyType.NONE
            ),
            SceneStep.NarrationStep(
                id = "c6_s2_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • CLASS, __init__ & SELF",
                text = "Selamat datang di The Blueprint Citadel! Bayangkan `class` seperti cetakan kue dan `object` adalah kuenya. Fungsi `def __init__(self, ...):` otomatis berjalan saat objek dibuat untuk mengisi `self.atribut`, dan setiap method wajib menerima `self` sebagai parameter pertamanya!",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE,
                systemBubbleText = "Memasuki The Blueprint Citadel: Protokol Object-Oriented aktif.",
                unlockClue = ClueDefinition(
                    id = "clue_ch6_oop",
                    chapterId = 6,
                    title = "Object-Oriented Programming (OOP) Python",
                    content = "• class Hero: adalah cetak biru (blueprint).\n• def __init__(self, nama): konstruktor saat objek dibuat (h = Hero(\"Dokja\")).\n• self merujuk ke instance objek itu sendiri (self.nama = nama).\n• Method adalah fungsi di dalam class, mis. def serang(self):\n• Inheritance: class Boss(Entity): mewarisi atribut & method dari Entity."
                )
            ),

            // ACT 2: BRANCHING ENCOUNTER — MENYELAMATKAN KESADARAN DR. ARKA
            SceneStep.NarrationStep(
                id = "c6_s3_arka",
                speaker = "DR. ARKA (Corrupted)",
                portrait = PortraitKey.VEX,
                showAriaCompanion = true,
                text = "self.corrupted = True... Siapa pun kalian... jangan dekati... The Null Kernel mengendalikan class utamaku agar virus tidak menyebar ke kota!",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.VEX,
                enemyAnim = EnemyAnimState.IDLE,
                systemBubbleText = "VEX: \"Itu Dr. Arka! Dia membungkus virus ke dalam objeknya sendiri!\""
            ),
            SceneStep.BranchChoiceStep(
                id = "c6_branch_arka",
                speaker = "VEX (\"Null\")",
                portrait = PortraitKey.VEX,
                showAriaCompanion = true,
                prompt = "Rantai kode error melilit altar Dr. Arka. Bagaimana kamu memulihkan class miliknya?",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                enemyType = EnemyType.VEX,
                options = listOf(
                    BranchOption(
                        id = "opt_ch6_patch",
                        label = "Buat Subclass turunan (class PureArchitect(Architect)) untuk meng-override virus!",
                        alignment = AlignmentChoice.PATCH,
                        replySpeaker = "ARIA",
                        replyPortrait = PortraitKey.ARIA,
                        replyText = "Pendekatan OOP yang elegan! Subclass murni berhasil mengisolasi virus — Origin Patch Key dari Dr. Arka terbuka dan serangan Boss melemah!",
                        consequenceBadge = "+1 PATCH • SECRET CLUE • KELEMAHAN BOSS",
                        unlockClue = ClueDefinition(
                            id = "clue_ch6_secret_origin",
                            chapterId = 6,
                            title = "[Secret Clue] Origin Patch Key",
                            content = "Fragmen kode Dr. Arka: class Purifier menyimpan multiplier 2x di method purify(self). Gunakan Purifier(150) untuk mencapai dmg 300!"
                        ),
                        weakensBoss = true
                    ),
                    BranchOption(
                        id = "opt_ch6_purge",
                        label = "Hancurkan instance objek Dr. Arka saat ini agar virusnya ikut terputus!",
                        alignment = AlignmentChoice.PURGE,
                        replySpeaker = "VEX (\"Null\")",
                        replyPortrait = PortraitKey.VEX,
                        replyText = "Keputusan tegas! Memutus instance langsung memberi +35 FORCE awal — tapi bersiaplah, arsitek utama itu akan melemah drastis.",
                        consequenceBadge = "+1 PURGE • +35 FORCE AWAL",
                        bonusForce = 35,
                        weakensBoss = false
                    )
                )
            ),

            // ACT 3: PRE-BATTLE MICRO-LESSON & SKIRMISH VS BLUEPRINT SENTINEL (110 HP)
            SceneStep.NarrationStep(
                id = "c6_s4_sentinel_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • PARAMETER SELF PADA METHOD",
                text = "Blueprint Sentinel menghadang! Ingat aturan emas OOP Python: jika method di dalam class ditulis `def roar():` tanpa `self`, Python akan melempar `TypeError` saat `sentinel.roar()` dipanggil karena objek otomatis mengirim dirinya sendiri sebagai argumen pertama!",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.BLUEPRINT_SENTINEL,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 110,
                enemyName = "Blueprint Sentinel",
                systemBubbleText = "Anomali Citadel: Blueprint Sentinel (110 HP) mengaktifkan perisai!"
            ),
            SceneStep.BugHuntStep(
                id = "c6_bughunt_sentinel",
                title = "Bug Hunt • Celah Method Sentinel",
                lessonSummary = "Temukan dan ketuk 1 baris kode pada class Sentinel yang akan menyebabkan TypeError saat method dipanggil (-55 HP)!",
                helpMateri = HelpMateriInfo(
                    title = "Parameter self pada Method Class",
                    summary = "Semua method instance di dalam class Python wajib menuliskan `self` sebagai parameter pertama, contoh: `def roar(self):`.",
                    codeExample = "class Sentinel:\n    def roar(self):\n        print(\"DEFEND CITADEL!\")"
                ),
                codeLines = listOf(
                    "class Sentinel:",
                    "    def __init__(self, hp):",
                    "        self.hp = hp",
                    "    def roar():",
                    "        print(\"DEFEND CITADEL!\")"
                ),
                bugLineIndex = 3,
                explanation = "Baris 4 salah karena `def roar():` tidak memiliki parameter `self`. Seharusnya `def roar(self):`.",
                damageToEnemy = 55,
                enemyMaxHp = 110,
                enemyName = "Blueprint Sentinel",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                enemyType = EnemyType.BLUEPRINT_SENTINEL,
                showAriaCompanion = true,
                isBoss = false
            ),
            SceneStep.QuizBattleStep(
                id = "c6_predict_shield",
                title = "Predict Output • Instance & Method",
                prompt = "Tebak output terminal dari instansiasi objek Shield berikut untuk menghancurkan Blueprint Sentinel (-55 HP):",
                codeSnippet = "class Shield:\n    def __init__(self, armor):\n        self.armor = armor\n    def boost(self):\n        return self.armor + 20\n\ns = Shield(50)\nprint(s.boost())",
                options = listOf("50", "70", "20", "TypeError"),
                correctIndex = 1,
                explanation = "`s = Shield(50)` mengisi `self.armor = 50`. Saat `s.boost()` dipanggil, ia mengembalikan `50 + 20 = 70`.",
                helpMateri = HelpMateriInfo(
                    title = "Instansiasi Objek & Pemanggilan Method",
                    summary = "Ketika `s = Shield(50)` dijalankan, `__init__` mengisi `self.armor = 50`. Memanggil `s.boost()` membaca nilai `self.armor` milik objek `s`.",
                    codeExample = "s = Shield(50)\nprint(s.boost())  # 70"
                ),
                damageToEnemy = 55,
                enemyMaxHp = 110,
                enemyName = "Blueprint Sentinel",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                enemyType = EnemyType.BLUEPRINT_SENTINEL,
                showAriaCompanion = true,
                isBoss = false
            ),

            // ACT 4: MULTI-PHASE BOSS BATTLE VS CORRUPTED ARCHITECT (280 HP)
            SceneStep.NarrationStep(
                id = "c6_s5_boss_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI BOSS • INSTANSIASI & METHOD PURIFIER",
                text = "Corrupted Architect (Dr. Arka) melancarkan `INSTANTIATING_METEOR()`! Untuk memurnikan class-nya, ciptakan objek nyata dari `class Purifier` dengan `blade = Purifier(150)`, lalu panggil method-nya dengan tanda titik: `blade.purify()`!",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.CORRUPTED_ARCHITECT,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 280,
                enemyName = "Corrupted Architect",
                systemBubbleText = "<BOSS BATTLE #6> Corrupted Architect (280 HP) — OVERRIDE_REALITY()"
            ),
            SceneStep.CodeChipsStep(
                id = "c6_boss_phase1",
                title = "Boss Fase 1 • Konstruktor __init__",
                lessonSummary = "Pilih 1 Code Chip untuk melengkapi nama fungsi konstruktor Python yang otomatis berjalan saat objek dibuat (-140 HP Boss).",
                helpMateri = HelpMateriInfo(
                    title = "Konstruktor __init__",
                    summary = "Konstruktor class di Python wajib bernama `__init__` (dua garis bawah di kiri dan kanan kata `init`).",
                    codeExample = "class Purifier:\n    def __init__(self, power):\n        self.power = power"
                ),
                templateSegments = listOf("def ", "(self, power): self.power = power"),
                chipOptions = listOf("__init__", "init", "__main__", "class"),
                expectedChipsInOrder = listOf("__init__"),
                explanation = "`__init__` adalah method konstruktor khusus di Python untuk menginisialisasi atribut instance saat objek diciptakan.",
                damageToEnemy = 140,
                enemyMaxHp = 280,
                enemyName = "Corrupted Architect",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                enemyType = EnemyType.CORRUPTED_ARCHITECT,
                showAriaCompanion = true,
                isBoss = true
            ),
            SceneStep.CodeBattleStep(
                id = "c6_boss_phase2",
                title = "Boss Fase 2 • Object Instantiation (MAIN.PY)",
                lessonSummary = "Lengkapi class `Purifier`, buat objek `blade` dengan `power = 150`, dan panggil method `purify()` untuk membebaskan Dr. Arka!",
                starterCode = """
                    class Purifier:
                        def __init__(self, power):
                            ____.power = power

                        def purify(self):
                            return self.power * 2

                    blade = ____(150)
                    dmg = blade.____()
                    print("Purify:", dmg)
                """.trimIndent(),
                codeChips = listOf("self", "Purifier", "purify", "class", "__init__"),
                hintText = "Simpan ke `self.power`, buat objek dengan `Purifier(150)`, lalu panggil `blade.purify()` sehingga `dmg == 300`.",
                helpMateri = HelpMateriInfo(
                    title = "Pola Membuat & Memakai Object",
                    summary = "Di dalam class, gunakan `self.atribut = nilai`. Untuk memakai class, buat objek `obj = NamaClass(arg)` lalu panggil `obj.nama_method()`.",
                    codeExample = "obj = NamaClass(150)\nhasil = obj.nama_method()\nprint(hasil)"
                ),
                validationRule = CodeValidationRule(
                    requiredKeywords = listOf("class", "def", "self"),
                    expectedVars = mapOf("dmg" to 300),
                    expectedStdoutContains = listOf("Purify: 300"),
                    minStdoutLines = 1
                ),
                damageToEnemy = 140,
                enemyMaxHp = 280,
                enemyName = "Corrupted Architect",
                showAriaCompanion = true,
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                enemyType = EnemyType.CORRUPTED_ARCHITECT,
                isBoss = true
            ),

            // ACT 5: LOOT DROP
            SceneStep.LootClaimStep(
                id = "c6_loot",
                enemyName = "Corrupted Architect",
                enemyMaxHp = 280,
                message = "Lingkaran sihir wireframe bersinar ungu-emas — rantai error pada Dr. Arka hancur! Klaim Epic Architect Core dari Cyber Loot.",
                backgroundKey = BackgroundKey.BLUEPRINT_CITADEL,
                enemyType = EnemyType.CORRUPTED_ARCHITECT
            )
        )
    )

    private val chapter7Script = ChapterScript(
        chapterId = 7,
        title = "Chapter 7",
        subtitle = "The Final Kernel — Zero-Point Core",
        rewardXp = 2500,
        rewardPoints = 3500,
        cliffhangerText = "Kernel Bumi stabil kembali! Apakah kamu meraih True Kernel Patch, Clean Reboot, atau Bitwise Rogue? Perjalananmu sebagai The Mystery Coder telah menaklukkan seluruh 7 Chapter!",
        steps = listOf(
            // ACT 1: DI AMBANG 0xDEADCODE & MICRO-LESSON ALGORITMA GABUNGAN
            SceneStep.NarrationStep(
                id = "c7_s1",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                text = "Kita sampai di titik nol: Zero-Point Kernel Core. Pilar-pilar hexadecimal 0xDEADCODE melayang menuju pusaran hitam di tengah realitas.",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE
            ),
            SceneStep.NarrationStep(
                id = "c7_s2_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • ALGORITMA FILTER, MAX & FUNGSI",
                text = "Di pertarungan puncak ini kita menggabungkan semua ilmu menjadi Algoritma Pembersih: mencari nilai maksimum dengan `>` (bukan `<`), serta menyaring sinyal positif (`if item > 0:`) di dalam loop `for` dan fungsi `def`!",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE,
                systemBubbleText = "VEX: \"Semua yang kita pelajari — variabel, kondisi, loop, fungsi, hingga class — akan diuji di sini.\"",
                unlockClue = ClueDefinition(
                    id = "clue_ch7_kernel",
                    chapterId = 7,
                    title = "Strategi Algoritma Final Debugging",
                    content = "Pecahkan masalah kompleks dengan decomposition:\n1. Filter data error dari list (if val > 0:).\n2. Proses dengan fungsi & loop bersih (def + for).\n3. Verifikasi hasil akhir sebelum menambal kernel utama!"
                )
            ),

            // ACT 2: BRANCHING ENCOUNTER — KEPUTUSAN NASIB KERNEL BUMI
            SceneStep.NarrationStep(
                id = "c7_s3_console",
                speaker = "DR. ARKA (Transmisi)",
                portrait = PortraitKey.HERO,
                showAriaCompanion = true,
                text = "Konsol akhir menampilkan dua protokol: APPLY ORIGIN PATCH vs EXECUTE HARD PURGE. Jika cukup banyak Secret Clues terkumpul, kita bisa menambal kernel tanpa menghapus ingatan kota!",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.VEX,
                enemyAnim = EnemyAnimState.IDLE,
                systemBubbleText = "KEPUTUSAN AKHIR: Pilih arah penyelesaian The Great Runtime Error."
            ),
            SceneStep.BranchChoiceStep(
                id = "c7_branch_ending",
                speaker = "VEX (\"Null\")",
                portrait = PortraitKey.VEX,
                showAriaCompanion = true,
                prompt = "Ini saat terakhir menentukan nasib Kernel Bumi. Protokol mana yang akan kamu jalankan?",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                enemyType = EnemyType.VEX,
                options = listOf(
                    BranchOption(
                        id = "opt_ch7_patch",
                        label = "Kita perbaiki Kernel tanpa menghapus satu ingatan warga pun (Origin Patch)!",
                        alignment = AlignmentChoice.PATCH,
                        replySpeaker = "VEX (\"Null\")",
                        replyPortrait = PortraitKey.VEX,
                        replyText = "Kau keras kepala sampai akhir... Baiklah, kali ini aku mempercayaimu dan bertarung di sisimu. Tunjukkan kekuatan Origin Patch!",
                        consequenceBadge = "+1 PATCH • SECRET CLUE • KELEMAHAN BOSS",
                        unlockClue = ClueDefinition(
                            id = "clue_ch7_origin_protocol",
                            chapterId = 7,
                            title = "[Secret Clue] Protokol Origin Patch",
                            content = "Kunci stabilisasi Kernel: fungsi stabilize(data) menyaring elemen > 0, menjumlahkannya, lalu mengembalikan total * 2 (= 300)!"
                        ),
                        weakensBoss = true
                    ),
                    BranchOption(
                        id = "opt_ch7_purge",
                        label = "Risikonya terlalu besar! Reset paksa semuanya sebelum menyebar (Hard Purge)!",
                        alignment = AlignmentChoice.PURGE,
                        replySpeaker = "VEX (\"Null\")",
                        replyPortrait = PortraitKey.VEX,
                        replyText = "Pilihan yang rasional! Mode Overclock penuh aktif (+50 FORCE). Mari kita bersihkan 0xDEADCODE dengan Clean Reboot!",
                        consequenceBadge = "+1 PURGE • +50 FORCE OVERCLOCK",
                        bonusForce = 50,
                        weakensBoss = false
                    )
                )
            ),

            // ACT 3: PRE-BATTLE MICRO-LESSON & SKIRMISH VS NULL VANGUARD (130 HP)
            SceneStep.NarrationStep(
                id = "c7_s4_vanguard_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • PENCARIAN MAX & FILTERING",
                text = "Null Vanguard menghadang! Ingat dua aturan algoritma: (1) Untuk mencari nilai terbesar (Max), ganti `best` hanya jika `s > best`. (2) Saat menjumlahkan sinyal positif saja, taruh `valid += p` di dalam cabang `if p > 0:`!",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NULL_VANGUARD,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 130,
                enemyName = "Null Vanguard",
                systemBubbleText = "Pengawal Inti Muncul: Null Vanguard (130 HP)!"
            ),
            SceneStep.BugHuntStep(
                id = "c7_bughunt_vanguard",
                title = "Bug Hunt • Logic Error Pencarian Max",
                lessonSummary = "Temukan 1 baris kode yang membuat nilai `best` gagal menemukan angka maksimum di dalam list (-65 HP)!",
                helpMateri = HelpMateriInfo(
                    title = "Algoritma Nilai Maksimum (Max)",
                    summary = "Untuk mencari nilai terbesar dalam list, periksa apakah elemen baru `s > best` (lebih besar dari rekor saat ini), bukan `<`.",
                    codeExample = "best = 0\nfor s in scores:\n    if s > best:\n        best = s"
                ),
                codeLines = listOf(
                    "scores = [10, 45, 25, 80]",
                    "best = 0",
                    "for s in scores:",
                    "    if s < best:",
                    "        best = s",
                    "print(\"Max:\", best)"
                ),
                bugLineIndex = 3,
                explanation = "Baris 4 salah menggunakan `<` (kurang dari), sehingga `best` tetap `0`. Seharusnya `if s > best:` untuk mencari nilai terbesar.",
                damageToEnemy = 65,
                enemyMaxHp = 130,
                enemyName = "Null Vanguard",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                enemyType = EnemyType.NULL_VANGUARD,
                showAriaCompanion = true,
                isBoss = false
            ),
            SceneStep.QuizBattleStep(
                id = "c7_predict_filter",
                title = "Predict Output • Filter & Sum",
                prompt = "Tebak hasil output terminal dari algoritma penyaringan sinyal positif berikut (-65 HP):",
                codeSnippet = "packets = [12, -5, 18, -2, 10]\nvalid = 0\nfor p in packets:\n    if p > 0:\n        valid += p\nprint(valid)",
                options = listOf("33", "40", "-7", "47"),
                correctIndex = 1,
                explanation = "Kondisi `if p > 0:` menyaring angka negatif (`-5`, `-2`), sehingga hanya `12 + 18 + 10 = 40` yang dijumlahkan.",
                helpMateri = HelpMateriInfo(
                    title = "Filtering Elemen Positif di Loop",
                    summary = "Kondisi `if p > 0:` di dalam `for` memastikan hanya angka lebih besar dari nol yang ikut diproses.",
                    codeExample = "for p in packets:\n    if p > 0:\n        valid += p"
                ),
                damageToEnemy = 65,
                enemyMaxHp = 130,
                enemyName = "Null Vanguard",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                enemyType = EnemyType.NULL_VANGUARD,
                showAriaCompanion = true,
                isBoss = false
            ),

            // ACT 4: MULTI-PHASE FINAL BOSS BATTLE VS THE NULL KERNEL (350 HP)
            SceneStep.NarrationStep(
                id = "c7_s5_boss_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "FINAL BOSS • KERNEL RESTORATION PROTOCOL",
                text = "THE NULL KERNEL (0xDEADCODE) terbuka! Ini fase terakhir: gabungkan Filtering (`if item > 0`), Loop (`for`), dan Fungsi (`def`) untuk membersihkan `streams` lalu memanggil `stabilize(streams)` sebagai serangan penutup!",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NULL_KERNEL,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 350,
                enemyName = "The Null Kernel",
                systemBubbleText = "<FINAL BOSS> The Null Kernel 0xDEADCODE (350 HP) — TERMINATING WORLD()"
            ),
            SceneStep.CodeChipsStep(
                id = "c7_boss_phase1",
                title = "Final Boss Fase 1 • Filter Sinyal Bersih",
                lessonSummary = "Pilih 1 Code Chip agar loop hanya menjumlahkan energi positif (lebih besar dari 0) (-175 HP Boss).",
                helpMateri = HelpMateriInfo(
                    title = "Operator Perbandingan Positif",
                    summary = "Bilangan positif adalah nilai yang lebih besar dari nol (`> 0`).",
                    codeExample = "for e in signals:\n    if e > 0:\n        clean += e"
                ),
                templateSegments = listOf("for e in signals: if e ", " 0: clean += e"),
                chipOptions = listOf(">", "<", "==", "!="),
                expectedChipsInOrder = listOf(">"),
                explanation = "Operator `>` memeriksa apakah nilai `e` lebih besar dari `0` sehingga sinyal negatif yang korup terabaikan.",
                damageToEnemy = 175,
                enemyMaxHp = 350,
                enemyName = "The Null Kernel",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                enemyType = EnemyType.NULL_KERNEL,
                showAriaCompanion = true,
                isBoss = true
            ),
            SceneStep.CodeBattleStep(
                id = "c7_boss_phase2",
                title = "Final Boss Fase 2 • Stabilize Kernel (MAIN.PY)",
                lessonSummary = "Bersihkan list `streams = [40, -99, 60, -10, 50]` dari sinyal negatif, jumlahkan lewat fungsi `stabilize(data)`, lalu lipatgandakan 2x hingga `kernel_power == 300`!",
                starterCode = """
                    def stabilize(data):
                        total = 0
                        for item in data:
                            if item ____ 0:
                                total ____ item
                        return total ____ 2

                    streams = [40, -99, 60, -10, 50]
                    kernel_power = ____(streams)
                    print("Kernel Power:", kernel_power)
                """.trimIndent(),
                codeChips = listOf(">", "+=", "*", "stabilize", "<", "="),
                hintText = "Filter `if item > 0:`, jumlahkan dengan `total += item`, kembalikan `total * 2` (`150 * 2 = 300`), dan panggil `stabilize(streams)`.",
                helpMateri = HelpMateriInfo(
                    title = "Gabungan def, for & if",
                    summary = "Fungsi menerima parameter list `data`, menyaring elemen positif dengan `if item > 0:`, mengakumulasi ke `total += item`, lalu mengembalikan `total * 2`.",
                    codeExample = "def proses(data):\n    total = 0\n    for x in data:\n        if x > 0:\n            total += x\n    return total * 2"
                ),
                validationRule = CodeValidationRule(
                    requiredKeywords = listOf("def", "for", "if", "return"),
                    expectedVars = mapOf("kernel_power" to 300),
                    expectedStdoutContains = listOf("Kernel Power: 300"),
                    minStdoutLines = 1
                ),
                damageToEnemy = 175,
                enemyMaxHp = 350,
                enemyName = "The Null Kernel",
                showAriaCompanion = true,
                backgroundKey = BackgroundKey.NULL_KERNEL,
                enemyType = EnemyType.NULL_KERNEL,
                isBoss = true
            ),

            // ACT 5: RESOLUSI & FINAL LOOT BOX
            SceneStep.LootClaimStep(
                id = "c7_loot",
                enemyName = "The Null Kernel",
                enemyMaxHp = 350,
                message = "Cahaya neon ungu & cyan merobek inti 0xDEADCODE hingga langit digital pulih! Klaim Final Boss Loot Box sekarang.",
                backgroundKey = BackgroundKey.NULL_KERNEL,
                enemyType = EnemyType.NULL_KERNEL
            )
        )
    )
}
