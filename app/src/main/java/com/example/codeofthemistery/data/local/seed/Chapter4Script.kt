package com.example.codeofthemistery.data.local.seed

import com.example.codeofthemistery.domain.model.AlignmentChoice
import com.example.codeofthemistery.domain.model.BackgroundKey
import com.example.codeofthemistery.domain.model.BranchOption
import com.example.codeofthemistery.domain.model.ChapterScript
import com.example.codeofthemistery.domain.model.ClueDefinition
import com.example.codeofthemistery.domain.model.CodeValidationRule
import com.example.codeofthemistery.domain.model.EnemyAnimState
import com.example.codeofthemistery.domain.model.EnemyType
import com.example.codeofthemistery.domain.model.HelpMateriInfo
import com.example.codeofthemistery.domain.model.HeroAnimState
import com.example.codeofthemistery.domain.model.PortraitKey
import com.example.codeofthemistery.domain.model.SceneStep

/**
 * Full 5-Act interactive script for Chapter 4 ("The Memory Vault").
 */
object Chapter4Script {

    val script: ChapterScript = ChapterScript(
        chapterId = 4,
        title = "Chapter 4",
        subtitle = "The Memory Vault",
        rewardXp = 1000,
        rewardPoints = 1500,
        cliffhangerText = "Seluruh arsip bangunan kota berhasil dipulihkan! Dari log rahasia yang baru terbuka, terungkap bahwa Dr. Arka ternyata masih hidup — terjebak di Blueprint Citadel. Namun sebelum ke sana, kamu harus melewati Echo Relay Tower yang kini dikuasai Vex!",
        steps = listOf(
            // ACT 1: ARSIP MEMORI KOTA YANG HILANG (BLACK-MARKET MEMORY VAULT)
            SceneStep.NarrationStep(
                id = "c4_s1_vault",
                speaker = "PROTAGONIS",
                portrait = PortraitKey.HERO,
                showAriaCompanion = true,
                text = "Semua bangunan yang menghilang di Chapter 1... ternyata tidak hancur! Semuanya mengambang sebagai kubus memori di gudang arsip ini?",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                heroAnim = HeroAnimState.RUN,
                enemyType = EnemyType.NONE,
                systemBubbleText = "Memasuki Distrik 04: Black-Market Memory Vault — Gudang Kubus Memori"
            ),
            SceneStep.NarrationStep(
                id = "c4_s2_aria_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • LIST & DICTIONARY",
                text = "Benar! Garbage Collector membuangnya ke Memory Vault. Di Python, List memakai kurung siku `[a, b, c]` dengan indeks selalu mulai dari `0` (jadi 3 item punya indeks `0, 1, 2`, dan `-1` untuk item terakhir). Sedangkan Dictionary memakai `{\"kunci\": nilai}` dan diakses lewat nama kuncinya!",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE,
                unlockClue = ClueDefinition(
                    id = "clue_ch4_structures",
                    chapterId = 4,
                    title = "List & Dictionary di Python",
                    content = "• List: Kumpulan data terurut, indeks mulai dari `0`. Contoh: `items = [\"Key\", \"Shield\"]`, pertama `items[0]`, terakhir `items[-1]`, tambah dengan `.append()`.\n• Dictionary: Pasangan `key: value`. Contoh: `user = {\"name\": \"Dokja\", \"hp\": 6}`, akses dengan `user[\"hp\"]`.\n• `len(data)` menghitung jumlah elemen di List atau Dictionary."
                )
            ),

            // ACT 2: BRANCHING ENCOUNTER — PENAWARAN VEX DI RUANG ARSIP
            SceneStep.NarrationStep(
                id = "c4_s3_vex_archive",
                speaker = "VEX (\"Null\")",
                portrait = PortraitKey.VEX_SERIOUS,
                showAriaCompanion = true,
                text = "Kau lagi. Aku tidak menyangka kau bisa melewati Loop Titan. Lihat kubus-kubus ini — penuh data rusak, termasuk memori lama seseorang bernama Dr. Arka.",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.VEX,
                enemyAnim = EnemyAnimState.IDLE,
                systemBubbleText = "Pertemuan di Ruang Arsip: Vex mengakses Lemari Cache Dr. Arka!"
            ),
            SceneStep.NarrationStep(
                id = "c4_s4_aria_warn",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                text = "Hati-hati! Vex sedang memindahkan data inti warga ke dalam list penampung untuk dihapus sekaligus!",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.VEX,
                enemyAnim = EnemyAnimState.IDLE
            ),
            SceneStep.BranchChoiceStep(
                id = "c4_branch_vault",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                prompt = "Backup memori warga hampir terhapus, sementara Vex memegang fragment kunci milik Dr. Arka. Langkah mana yang kamu ambil?",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                enemyType = EnemyType.VEX,
                options = listOf(
                    BranchOption(
                        id = "opt_c4_patch_backup",
                        label = "Pulihkan daftar backup memori warga ke server cadangan lebih dulu!",
                        alignment = AlignmentChoice.PATCH,
                        replySpeaker = "ARIA",
                        replyPortrait = PortraitKey.ARIA,
                        replyText = "Backup memori warga (`backup_list`) berhasil diselamatkan! Di dalam arsip cadangan itu terselip Secret Clue catatan Dr. Arka (`key = \"origin_patch\"`) dan 1 Syntax Potion darurat!",
                        consequenceBadge = "+1 PATCH • SECRET CLUE 'origin_patch' • SYNTAX POTION +1",
                        unlockClue = ClueDefinition(
                            id = "clue_ch4_secret_origin_patch",
                            chapterId = 4,
                            title = "[Secret Clue] Log Dr. Arka — key = \"origin_patch\"",
                            content = "Catatan terenkripsi Dr. Arka menyimpan kunci rahasia `\"origin_patch\"` di dalam dictionary `key_data`: gunakan `key_data[\"origin_patch\"]` di MAIN.PY untuk serangan Overdrive 270!"
                        ),
                        weakensBoss = true,
                        bonusItemId = "item_syntax_potion",
                        bonusItemQuantity = 1
                    ),
                    BranchOption(
                        id = "opt_c4_purge_arka",
                        label = "Rebut langsung fragment memori Dr. Arka dari tangan Vex!",
                        alignment = AlignmentChoice.PURGE,
                        replySpeaker = "VEX (\"Null\")",
                        replyPortrait = PortraitKey.VEX_SERIOUS,
                        replyText = "Cepat juga refleks-mu! Ambil saja lonjakan energi fragment itu (+30 FORCE), tapi aku sudah memicu protokol penjaga Cache Phantom. Semoga indeks-mu tidak meleset!",
                        consequenceBadge = "+1 PURGE • +30 FORCE AWAL",
                        bonusForce = 30,
                        weakensBoss = false
                    )
                )
            ),

            // ACT 3: PRE-BATTLE MICRO-LESSON & SKIRMISH — DATA MIMIC AMBUSH (100 HP)
            SceneStep.NarrationStep(
                id = "c4_s5_mimic_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • BATAS INDEKS (LEN - 1) & MUTASI DICT",
                text = "Awas jebakan Data Mimic! Ingat: jika panjang list (`len`) adalah `3`, maka indeks maksimal yang sah adalah `len - 1` (yaitu `2`). Lalu untuk mengubah nilai di Dictionary, cukup lakukan assignment seperti `dict[\"key\"] = nilai_baru`.",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.DATA_MIMIC,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 100,
                enemyName = "Data Mimic",
                systemBubbleText = "Anomali Arsip: Data Mimic (100 HP) menyamar di antara kubus memori!"
            ),
            SceneStep.BugHuntStep(
                id = "c4_bughunt_mimic",
                title = "Bug Hunt • Bongkar Jebakan IndexError",
                lessonSummary = "Temukan dan ketuk 1 baris kode Python yang memicu IndexError untuk menghancurkan penyamaran Data Mimic (-50 HP)!",
                helpMateri = HelpMateriInfo(
                    title = "Indeks List Dimulai dari 0 (IndexError)",
                    summary = "Indeks List di Python selalu dimulai dari `0`. List dengan 3 elemen (`[\"alpha\", \"beta\", \"gamma\"]`) hanya memiliki indeks `0`, `1`, dan `2` — mengakses indeks `3` akan memicu `IndexError`.",
                    codeExample = "keys = [\"alpha\", \"beta\", \"gamma\"]\nprint(keys[0])  # alpha\nprint(keys[2])  # gamma (elemen terakhir)"
                ),
                codeLines = listOf(
                    "keys = [\"alpha\", \"beta\", \"gamma\"]",
                    "print(keys[0])",
                    "print(keys[3])",
                    "print(len(keys))"
                ),
                bugLineIndex = 2,
                explanation = "Baris 3 salah karena `keys` hanya punya indeks `0, 1, 2`; mengakses `keys[3]` memicu `IndexError`!",
                damageToEnemy = 50,
                enemyMaxHp = 100,
                enemyName = "Data Mimic",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                enemyType = EnemyType.DATA_MIMIC,
                showAriaCompanion = true,
                isBoss = false
            ),
            SceneStep.QuizBattleStep(
                id = "c4_predict_mimic",
                title = "Predict Output • Mutasi Dictionary",
                prompt = "Tebak output terminal dari perubahan nilai Dictionary berikut untuk menumbangkan Data Mimic (-50 HP):",
                codeSnippet = """
                    vault = {"sector": 4, "locked": True}
                    vault["locked"] = False
                    print(vault["sector"], vault["locked"])
                """.trimIndent(),
                options = listOf("4 True", "4 False", "sector False", "KeyError"),
                correctIndex = 1,
                explanation = "`vault[\"locked\"] = False` memperbarui nilai kunci `\"locked\"` menjadi `False`, sehingga terminal mencetak `4 False`!",
                helpMateri = HelpMateriInfo(
                    title = "Mengubah Nilai Dictionary (Mutable)",
                    summary = "Nilai Dictionary bersifat mutable (bisa diubah). `vault[\"locked\"] = False` mengganti nilai kunci `\"locked\"` dari `True` menjadi `False` tanpa mengubah kunci lainnya.",
                    codeExample = "vault = {\"sector\": 4, \"locked\": True}\nvault[\"locked\"] = False\nprint(vault[\"locked\"])  # False"
                ),
                damageToEnemy = 50,
                enemyMaxHp = 100,
                enemyName = "Data Mimic",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                enemyType = EnemyType.DATA_MIMIC,
                showAriaCompanion = true,
                isBoss = false
            ),

            // ACT 4: MULTI-PHASE BOSS BATTLE — CACHE PHANTOM (220 HP)
            SceneStep.NarrationStep(
                id = "c4_s6_boss_intro",
                speaker = "SYSTEM",
                portrait = PortraitKey.NONE,
                showAriaCompanion = true,
                text = "Bayangan bercahaya cyan-merah menyusun ulang kubus memori yang berhamburan menjadi tubuh raksasa tanpa wajah — Boss Cache Phantom bangkit menjaga inti Vault!",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.CACHE_PHANTOM,
                enemyAnim = EnemyAnimState.ATTACK,
                enemyMaxHp = 220,
                enemyName = "Cache Phantom",
                systemBubbleText = "<BOSS ALERT> Cache Phantom (220 HP) terbentuk dari kubus memori rusak!"
            ),
            SceneStep.NarrationStep(
                id = "c4_s7_boss_briefing",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI BOSS • ITERASI LIST & AKSES DICTIONARY",
                text = "Cache Phantom menyembunyikan inti aslinya di dalam List target dan Dictionary kunci! Kita bisa memakai `for elemen in nama_list:` untuk mengiterasi semua isi list satu per satu, lalu mengambil nilai Dictionary lewat `dict[\"nama_key\"]`!",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.CACHE_PHANTOM,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 220,
                enemyName = "Cache Phantom"
            ),
            SceneStep.CodeChipsStep(
                id = "c4_boss_phase1",
                title = "Boss Fase 1 • Akses Inti Dictionary & List",
                lessonSummary = "Diketahui `cores = [20, 45, 90]` dan `meta = {\"weak\": 2}`. Pilih 1 chip untuk mengambil nilai `90` menggunakan indeks dari `meta[\"weak\"]` (-110 HP Boss)!",
                helpMateri = HelpMateriInfo(
                    title = "Menggunakan Nilai Dictionary sebagai Indeks List",
                    summary = "Jika `meta[\"weak\"]` bernilai `2`, maka `cores[meta[\"weak\"]]` dievaluasi menjadi `cores[2]`, yaitu elemen ketiga (`90`).",
                    codeExample = "cores = [20, 45, 90]\nmeta = {\"weak\": 2}\ntarget = cores[meta[\"weak\"]]  # 90"
                ),
                templateSegments = listOf("target = cores[", "]"),
                chipOptions = listOf("meta[\"weak\"]", "meta[2]", "\"weak\"", "3"),
                expectedChipsInOrder = listOf("meta[\"weak\"]"),
                explanation = "Karena `meta[\"weak\"]` bernilai `2`, maka `cores[meta[\"weak\"]]` mengambil elemen indeks 2 yaitu `90`!",
                damageToEnemy = 110,
                enemyMaxHp = 220,
                enemyName = "Cache Phantom",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                enemyType = EnemyType.CACHE_PHANTOM,
                showAriaCompanion = true,
                isBoss = true
            ),
            SceneStep.CodeBattleStep(
                id = "c4_boss_phase2",
                title = "Boss Fase 2 • Memory Extraction (MAIN.PY)",
                lessonSummary = "Inti Phantom terbuka! Lengkapi 2 slot ____ untuk menjumlahkan seluruh angka di list `nodes` serta mengambil nilai kunci `\"power\"` (atau `\"origin_patch\"` jika Secret Clue aktif) dari dictionary `key_data`!",
                starterCode = """
                    nodes = [30, 40, 50]
                    key_data = {"code": "0xFA", "power": 80, "origin_patch": 150}
                    total = 0

                    for val in ____:
                        total += val

                    final_hit = total + key_data[____]
                    print("Vault Hit:", final_hit)
                """.trimIndent(),
                codeChips = listOf("nodes", "\"power\"", "\"origin_patch\"", "key_data", "\"code\"", "3"),
                hintText = "Iterasi langsung atas list `nodes`, lalu ambil nilai `80` dengan key string `\"power\"` (atau `\"origin_patch\"` untuk Overdrive `270` bila Secret Clue terbuka!).",
                helpMateri = HelpMateriInfo(
                    title = "Iterasi List dengan for & Akses Dictionary",
                    summary = "`for val in nodes:` mengambil setiap angka (`30`, `40`, `50`) ke dalam `val` sehingga `total = 120`. Akses dictionary selalu menggunakan kunci string di dalam kurung siku: `key_data[\"power\"]`.",
                    codeExample = "nodes = [30, 40, 50]\ntotal = 0\nfor val in nodes:\n    total += val\nprint(total + key_data[\"power\"])"
                ),
                validationRule = CodeValidationRule(
                    requiredKeywords = listOf("for", "in"),
                    expectedVars = mapOf("total" to 120),
                    allowedVarValues = mapOf("final_hit" to listOf(200, 270)),
                    expectedStdoutContains = listOf("Vault Hit:"),
                    minStdoutLines = 1
                ),
                damageToEnemy = 110,
                enemyMaxHp = 220,
                enemyName = "Cache Phantom",
                showAriaCompanion = true,
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                enemyType = EnemyType.CACHE_PHANTOM,
                isBoss = true,
                overdriveVarName = "final_hit",
                overdriveVarValue = 270,
                overdriveBadgeText = "ORIGIN PATCH AKTIF • OVERDRIVE 270 TERBUKA"
            ),

            // ACT 5: RESOLUTION & LOOT CLAIM
            SceneStep.NarrationStep(
                id = "c4_s8_resolution",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                text = "Kubus memori kembali tertata rapi dan Cache Phantom lenyap! Seluruh arsip bangunan kota berhasil dipulihkan — dan lihat log yang baru terbuka: Dr. Arka ternyata masih hidup di Blueprint Citadel!",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.CACHE_PHANTOM,
                enemyAnim = EnemyAnimState.DEATH,
                enemyMaxHp = 0,
                enemyName = "Cache Phantom"
            ),
            SceneStep.LootClaimStep(
                id = "c4_loot",
                enemyName = "Cache Phantom",
                enemyMaxHp = 220,
                message = "Cache Phantom berhasil ditaklukkan! Ketuk peti Cyber Loot di arena — atau tekan tombol di bawah — untuk mengambil jarahan langka Memory Vault.",
                backgroundKey = BackgroundKey.MEMORY_VAULT,
                enemyType = EnemyType.CACHE_PHANTOM
            )
        )
    )
}
