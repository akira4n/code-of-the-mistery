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
 * Full 5-Act interactive script for Chapter 2 ("Branching Protocol, Break the Firewall").
 */
object Chapter2Script {

    val script: ChapterScript = ChapterScript(
        chapterId = 2,
        title = "Chapter 2",
        subtitle = "Branching Protocol, Break the Firewall",
        rewardXp = 650,
        rewardPoints = 800,
        cliffhangerText = "Dari layar monitor stasiun, sinyal utama anomali tidak berasal dari bawah tanah — melainkan dari Clockwork Data Spire, menara jam digital raksasa yang jarumnya terus berputar mundur tanpa henti dalam Infinite Loop!",
        steps = listOf(
            // ACT 1: MASUK KE PERON TERLARANG (SUBWAY STATION 05)
            SceneStep.NarrationStep(
                id = "c2_s1_subway",
                speaker = "PROTAGONIS",
                portrait = PortraitKey.HERO,
                showAriaCompanion = true,
                text = "Udara di bawah tanah dingin sekali... Kenapa semua kereta berhenti di tempat yang sama, dan gerbang peron tertutup pagar laser?",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                heroAnim = HeroAnimState.RUN,
                enemyType = EnemyType.NONE,
                systemBubbleText = "Memasuki Distrik 05: Subway Station 05 — Gerbang Firewall Laser Aktif!"
            ),
            SceneStep.NarrationStep(
                id = "c2_s2_aria_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • IF / ELIF / ELSE & LOGIKA",
                text = "Sistem persinyalan stasiun dibajak oleh protokol percabangan rusak! Di Python, gunakan `if` untuk syarat pertama, `elif` (*else if*) untuk syarat cadangan jika yang pertama salah, dan `else:` sebagai penutup. Jangan lupa tanda `:` di akhir setiap baris syarat!",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE,
                unlockClue = ClueDefinition(
                    id = "clue_ch2_if",
                    chapterId = 2,
                    title = "Percabangan if / elif / else & Logika Boolean",
                    content = "• `if kondisi_1:` dicek paling awal.\n• `elif kondisi_2:` dicek jika `if` bernilai `False`.\n• `else:` dijalankan jika semua kondisi di atas `False`.\n• `and` butuh kedua sisi `True`; `or` butuh minimal satu `True`; `not` membalik `True ↔ False`."
                )
            ),
            SceneStep.NarrationStep(
                id = "c2_s3_rina",
                speaker = "WARGA TERJEBAK (RINA)",
                portrait = PortraitKey.RINA,
                showAriaCompanion = true,
                text = "Tolong! Pintu gerbang peron terkunci, dan drone patroli menyisir dari terowongan utara! Kami tidak bisa keluar!",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.NONE
            ),

            // ACT 2: BRANCHING ENCOUNTER — RUANG KONTROL VS JALUR CEPAT VEX
            SceneStep.NarrationStep(
                id = "c2_s4_signals",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                text = "Aku mendeteksi dua sinyal di depan. Di kiri ada Ruang Kontrol tempat Rina dan 3 warga lain terjebak di balik pintu kode. Di kanan ada Jalur Cepat Vex menuju terowongan inti.",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.VEX,
                enemyAnim = EnemyAnimState.IDLE,
                systemBubbleText = "Dua Sinyal Terdeteksi: Ruang Kontrol (Kiri) vs Jalur Pintas Vex (Kanan)"
            ),
            SceneStep.BranchChoiceStep(
                id = "c2_branch_station",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                prompt = "Warga memohon bantuan sementara Vex bersiap merusak panel inti stasiun. Cabang tindakan mana yang akan kamu pilih?",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                enemyType = EnemyType.VEX,
                options = listOf(
                    BranchOption(
                        id = "opt_c2_patch_rescue",
                        label = "Buka pintu Ruang Kontrol dan selamatkan Rina serta warga dulu!",
                        alignment = AlignmentChoice.PATCH,
                        replySpeaker = "RINA",
                        replyPortrait = PortraitKey.RINA,
                        replyText = "Terima kasih sudah kembali untuk kami! Ambil Access Card stasiun dan Syntax Potion ini — frekuensi kartu ini bisa membypass radar Rogue Drone di peron!",
                        consequenceBadge = "+1 PATCH • ACCESS CARD • SYNTAX POTION +1",
                        unlockClue = ClueDefinition(
                            id = "clue_ch2_secret_access_card",
                            chapterId = 2,
                            title = "[Secret Clue] Access Card — Frekuensi Bypass Radar",
                            content = "Access Card dari Rina melemahkan pertahanan Rogue Surveillance Drone dan membuka mode Overdrive Bypass: atur `damage = 120` di MAIN.PY untuk serangan kritikal!"
                        ),
                        weakensBoss = true,
                        bonusItemId = "item_syntax_potion",
                        bonusItemQuantity = 1
                    ),
                    BranchOption(
                        id = "opt_c2_purge_vex",
                        label = "Kejar Vex lewat jalur pintas sebelum dia menghancurkan panel stasiun!",
                        alignment = AlignmentChoice.PURGE,
                        replySpeaker = "VEX (\"Null\")",
                        replyPortrait = PortraitKey.VEX_SERIOUS,
                        replyText = "Akhirnya kau paham prioritas! Aku memangkas firewall utara — ambil lonjakan daya ini (+20 FORCE). Tunjukkan kau bisa menaklukkan Drone patroliku!",
                        consequenceBadge = "+1 PURGE • +20 FORCE AWAL",
                        bonusForce = 20,
                        weakensBoss = false
                    )
                )
            ),

            // ACT 3: SKIRMISH MINI-PUZZLE — SECURITY TURRET GATE (70 HP)
            SceneStep.NarrationStep(
                id = "c2_s5_turret_lesson",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI PYTHON • TITIK DUA (:) & OPERATOR NOT",
                text = "Awas, Security Turret menjaga gerbang! Ingat aturan emas percabangan: setiap header `if`, `elif`, atau `else` wajib diakhiri titik dua (`:`) dan operator `not` membalik nilai logika (`not False` menjadi `True`).",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.TURRET,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 70,
                enemyName = "Security Turret",
                systemBubbleText = "ACCESS DENIED. VERIFY LOGIC GATE TO DISABLE TURRET (70 HP)."
            ),
            SceneStep.BugHuntStep(
                id = "c2_bughunt_turret",
                title = "Bug Hunt • Lumpuhkan Security Turret",
                lessonSummary = "Temukan dan ketuk 1 baris kode Python yang menyebabkan SyntaxError untuk merusak modul bidik Security Turret (-35 HP)!",
                helpMateri = HelpMateriInfo(
                    title = "Aturan Titik Dua (:) pada Blok Percabangan",
                    summary = "Setiap blok `if kondisi:`, `elif kondisi:`, dan `else:` di Python wajib ditutup dengan tanda `:` sebelum baris berindentasi di bawahnya.",
                    codeExample = "if clearance >= 3 and has_pass:\n    print(\"GATE OPEN\")\nelse:\n    print(\"LOCKED\")"
                ),
                codeLines = listOf(
                    "clearance = 4",
                    "has_pass = True",
                    "if clearance >= 3 and has_pass",
                    "    print(\"GATE OPEN\")",
                    "else:",
                    "    print(\"LOCKED\")"
                ),
                bugLineIndex = 2,
                explanation = "Baris 3 kekurangan tanda titik dua `:` di akhir kondisi `if`!",
                damageToEnemy = 35,
                enemyMaxHp = 70,
                enemyName = "Security Turret",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                enemyType = EnemyType.TURRET,
                showAriaCompanion = true,
                isBoss = false
            ),
            SceneStep.QuizBattleStep(
                id = "c2_predict_turret",
                title = "Predict Output • Matikan Gerbang Laser",
                prompt = "Tebak output terminal dari logika sinyal berikut untuk menghancurkan Security Turret (-35 HP):",
                codeSnippet = """
                    speed = 85
                    alert = False
                    if speed > 90 or alert:
                        print("RED")
                    elif speed >= 80 and not alert:
                        print("AMBER")
                    else:
                        print("GREEN")
                """.trimIndent(),
                options = listOf("RED", "AMBER", "GREEN", "RED AMBER"),
                correctIndex = 1,
                explanation = "`speed > 90 or alert` bernilai False, lalu `elif 85 >= 80 and not False` bernilai True sehingga mencetak `AMBER`!",
                helpMateri = HelpMateriInfo(
                    title = "Operator and, or, not & Eksekusi Berurutan",
                    summary = "`or` bernilai True jika salah satu sisi benar. `and` butuh kedua sisi benar. `not False` berarti `True`. Python hanya menjalankan cabang pertama yang bernilai True!",
                    codeExample = "speed = 85\nalert = False\n# 85 >= 80 (True) and not False (True) -> True"
                ),
                damageToEnemy = 35,
                enemyMaxHp = 70,
                enemyName = "Security Turret",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                enemyType = EnemyType.TURRET,
                showAriaCompanion = true,
                isBoss = false
            ),

            // ACT 4: MULTI-PHASE BOSS BATTLE — ROGUE SURVEILLANCE DRONE (150 HP)
            SceneStep.NarrationStep(
                id = "c2_s6_boss_intro",
                speaker = "VEX (\"Null\")",
                portrait = PortraitKey.VEX_SERIOUS,
                showAriaCompanion = true,
                text = "Drone itu mengevaluasi jarakmu setiap milidetik! Jika logikamu bercabang terlalu lambat, kau habis!",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.DRONE,
                enemyAnim = EnemyAnimState.ATTACK,
                enemyMaxHp = 150,
                enemyName = "Rogue Drone",
                systemBubbleText = "<BOSS ALERT> Rogue Surveillance Drone (150 HP) mengudara di atas rel!"
            ),
            SceneStep.NarrationStep(
                id = "c2_s7_boss_briefing",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                microLessonBadge = "MATERI BOSS • PRIORITAS KURUNG (...) & MULTI-CABANG",
                text = "Gabungkan tanda kurung `(...)` saat mencampur `or` dan `and` agar prioritasnya jelas, lalu susun tiga cabang: jarak dekat (`< 5`), jarak menengah (`elif distance <= 15`), dan jarak jauh (`else`).",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.DRONE,
                enemyAnim = EnemyAnimState.IDLE,
                enemyMaxHp = 150,
                enemyName = "Rogue Drone"
            ),
            SceneStep.QuizBattleStep(
                id = "c2_boss_phase1",
                title = "Boss Fase 1 • Retas Radar Rogue Drone",
                prompt = "Drone hanya rentan jika `shield == 0` ATAU (`battery < 20` DAN `overheated == True`). Manakah kondisi Python yang tepat?",
                options = listOf(
                    "shield == 0 and (battery < 20 or overheated == True)",
                    "shield == 0 or (battery < 20 and overheated == True)",
                    "shield = 0 or battery < 20 and overheated = True",
                    "(shield == 0 or battery < 20) and overheated == True"
                ),
                correctIndex = 1,
                explanation = "Kurung `(...)` mengelompokkan syarat `battery < 20 and overheated == True`, lalu digabung `or` dengan `shield == 0`!",
                helpMateri = HelpMateriInfo(
                    title = "Pengelompokan Logika dengan Tanda Kurung (...)",
                    summary = "Gunakan tanda kurung `(...)` untuk mengelompokkan syarat `and` di dalam `or`: `A or (B and C)`. Pastikan memakai `==` untuk perbandingan, bukan `=`.",
                    codeExample = "if shield == 0 or (battery < 20 and overheated == True):\n    print(\"TARGET RENTAN!\")"
                ),
                damageToEnemy = 75,
                enemyMaxHp = 150,
                enemyName = "Rogue Drone",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                enemyType = EnemyType.DRONE,
                showAriaCompanion = true,
                isBoss = true
            ),
            SceneStep.CodeBattleStep(
                id = "c2_boss_phase2",
                title = "Boss Fase 2 • Protocol Overload (MAIN.PY)",
                lessonSummary = "Radar terbuka! Lengkapi 4 slot ____ untuk cabang if/elif/else pada `distance = 12` agar `mode = \"STRIKE\"` dan `damage = 80` (atau `120` jika Access Card aktif)!",
                starterCode = """
                    distance = 12
                    mode = "WAIT"
                    damage = 0

                    if distance ____ 5:
                        mode = "MELEE"
                        damage = 50
                    ____ distance <= 15:
                        mode = ____
                        damage = ____
                    else:
                        mode = "SCAN"
                        damage = 20

                    print(mode, damage)
                """.trimIndent(),
                codeChips = listOf("<", "elif", "\"STRIKE\"", "80", "120", "else", "=="),
                hintText = "Isi kondisi pertama dengan `<` (atau `<=`), isi baris berikutnya dengan `elif`, lalu isi `mode = \"STRIKE\"` dan `damage = 80` (atau `120` bila Access Card aktif!).",
                helpMateri = HelpMateriInfo(
                    title = "Struktur Multi-Cabang if / elif / else",
                    summary = "Urutan cabang multi-kondisi: `if syarat1:` → `elif syarat2:` → `else:`. Karena `distance = 12`, cabang kedua (`<= 15`) akan terpilih dan mencetak `STRIKE 80`.",
                    codeExample = "if distance < 5:\n    mode = \"MELEE\"\nelif distance <= 15:\n    mode = \"STRIKE\"\n    damage = 80"
                ),
                validationRule = CodeValidationRule(
                    requiredKeywords = listOf("if", "elif", "else"),
                    requiredPatterns = listOf("""if\s+distance\s*<=?\s*5\s*:"""),
                    expectedVars = mapOf("mode" to "STRIKE"),
                    allowedVarValues = mapOf("damage" to listOf(80, 120)),
                    expectedStdoutContains = listOf("STRIKE"),
                    minStdoutLines = 1
                ),
                damageToEnemy = 75,
                enemyMaxHp = 150,
                enemyName = "Rogue Drone",
                showAriaCompanion = true,
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                enemyType = EnemyType.DRONE,
                isBoss = true,
                overdriveVarName = "damage",
                overdriveVarValue = 120,
                overdriveBadgeText = "ACCESS CARD AKTIF • OVERDRIVE BYPASS 120 TERBUKA"
            ),

            // ACT 5: RESOLUTION & LOOT CLAIM
            SceneStep.NarrationStep(
                id = "c2_s8_resolution",
                speaker = "ARIA",
                portrait = PortraitKey.ARIA,
                showAriaCompanion = true,
                text = "Rogue Drone jatuh hancur! Protokol persinyalan Subway Station 05 kembali normal, dan Rina bersama para warga kini aman menuju shelter.",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                heroAnim = HeroAnimState.IDLE,
                enemyType = EnemyType.DRONE,
                enemyAnim = EnemyAnimState.DEATH,
                enemyMaxHp = 0,
                enemyName = "Rogue Drone"
            ),
            SceneStep.LootClaimStep(
                id = "c2_loot",
                enemyName = "Rogue Drone",
                enemyMaxHp = 150,
                message = "Rogue Surveillance Drone tumbang! Ketuk peti Cyber Loot di arena — atau tekan tombol di bawah — untuk mengambil inti prosesor & bonus Chapter 2.",
                backgroundKey = BackgroundKey.SUBWAY_FIREWALL,
                enemyType = EnemyType.DRONE
            )
        )
    )
}
