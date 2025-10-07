package com.example.tetrisgame.data.models

import kotlinx.serialization.Serializable

/**
 * Achievement category types
 */
enum class AchievementCategory {
    SCORE,
    LEVEL,
    LINES,
    SPEED,
    SKILL,
    SURVIVAL,
    MODE  // Mode-specific achievements
}

/**
 * Achievement rarity levels
 */
enum class AchievementRarity(val stars: Int) {
    COMMON(1),
    RARE(3),
    EPIC(4),
    LEGENDARY(5)
}

/**
 * Achievement data model
 */
@Serializable
data class Achievement(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,  // Emoji
    val category: AchievementCategory,
    val rarity: AchievementRarity,
    val targetValue: Int,  // Target to unlock
    var currentProgress: Int = 0,  // Current progress
    var unlockedAt: Long? = null,  // Timestamp when unlocked
    val isSecret: Boolean = false  // Hidden until unlocked
) {
    val isUnlocked: Boolean
        get() = unlockedAt != null

    val progressPercentage: Int
        get() = if (targetValue > 0) {
            ((currentProgress.toFloat() / targetValue) * 100).toInt().coerceIn(0, 100)
        } else 100
}

/**
 * Predefined achievements
 */
object Achievements {

    // SCORE Achievements
    val BRONZE_SCORER = Achievement(
        id = "bronze_scorer",
        name = "Bronze Scorer",
        description = "Reach 1,000 points",
        icon = "🥉",
        category = AchievementCategory.SCORE,
        rarity = AchievementRarity.COMMON,
        targetValue = 1000
    )

    val SILVER_SCORER = Achievement(
        id = "silver_scorer",
        name = "Silver Scorer",
        description = "Reach 5,000 points",
        icon = "🥈",
        category = AchievementCategory.SCORE,
        rarity = AchievementRarity.COMMON,
        targetValue = 5000
    )

    val GOLD_SCORER = Achievement(
        id = "gold_scorer",
        name = "Gold Scorer",
        description = "Reach 10,000 points",
        icon = "🥇",
        category = AchievementCategory.SCORE,
        rarity = AchievementRarity.RARE,
        targetValue = 10000
    )

    val DIAMOND_SCORER = Achievement(
        id = "diamond_scorer",
        name = "Diamond Scorer",
        description = "Reach 50,000 points",
        icon = "💎",
        category = AchievementCategory.SCORE,
        rarity = AchievementRarity.EPIC,
        targetValue = 50000
    )

    val LEGEND = Achievement(
        id = "legend",
        name = "Legend",
        description = "Reach 100,000 points",
        icon = "👑",
        category = AchievementCategory.SCORE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 100000
    )

    // LEVEL Achievements
    val BEGINNER = Achievement(
        id = "beginner",
        name = "Beginner",
        description = "Reach Level 3",
        icon = "🌱",
        category = AchievementCategory.LEVEL,
        rarity = AchievementRarity.COMMON,
        targetValue = 3
    )

    val GETTING_HOT = Achievement(
        id = "getting_hot",
        name = "Getting Hot",
        description = "Reach Level 5",
        icon = "🔥",
        category = AchievementCategory.LEVEL,
        rarity = AchievementRarity.COMMON,
        targetValue = 5
    )

    val ON_FIRE = Achievement(
        id = "on_fire",
        name = "On Fire",
        description = "Reach Level 10",
        icon = "⚡",
        category = AchievementCategory.LEVEL,
        rarity = AchievementRarity.RARE,
        targetValue = 10
    )

    val MASTER = Achievement(
        id = "master",
        name = "Master",
        description = "Reach Level 15",
        icon = "🚀",
        category = AchievementCategory.LEVEL,
        rarity = AchievementRarity.EPIC,
        targetValue = 15
    )

    val GRANDMASTER = Achievement(
        id = "grandmaster",
        name = "Grandmaster",
        description = "Reach Level 20",
        icon = "🌟",
        category = AchievementCategory.LEVEL,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 20
    )

    // LINE Clear Achievements
    val FIRST_BLOOD = Achievement(
        id = "first_blood",
        name = "First Blood",
        description = "Clear your first line",
        icon = "🎯",
        category = AchievementCategory.LINES,
        rarity = AchievementRarity.COMMON,
        targetValue = 1
    )

    val TETRIS_MASTER = Achievement(
        id = "tetris_master",
        name = "Tetris!",
        description = "Clear 4 lines at once",
        icon = "💥",
        category = AchievementCategory.LINES,
        rarity = AchievementRarity.RARE,
        targetValue = 1  // Special: tracks 4-line clears
    )

    val COMBO_KING = Achievement(
        id = "combo_king",
        name = "Combo King",
        description = "Clear 20 lines in single game",
        icon = "🔥",
        category = AchievementCategory.LINES,
        rarity = AchievementRarity.RARE,
        targetValue = 20
    )

    val CENTURY = Achievement(
        id = "century",
        name = "Century",
        description = "Clear 100 total lines (lifetime)",
        icon = "🏆",
        category = AchievementCategory.LINES,
        rarity = AchievementRarity.EPIC,
        targetValue = 100
    )

    val LINE_MASTER = Achievement(
        id = "line_master",
        name = "Line Master",
        description = "Clear 1,000 total lines (lifetime)",
        icon = "💯",
        category = AchievementCategory.LINES,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 1000
    )

    // SKILL Achievements
    val HARD_DROPPER = Achievement(
        id = "hard_dropper",
        name = "Hard Dropper",
        description = "Use hard drop 50 times",
        icon = "⬇️",
        category = AchievementCategory.SKILL,
        rarity = AchievementRarity.COMMON,
        targetValue = 50
    )

    val ROTATION_MASTER = Achievement(
        id = "rotation_master",
        name = "Rotation Master",
        description = "Rotate pieces 200 times",
        icon = "🔄",
        category = AchievementCategory.SKILL,
        rarity = AchievementRarity.RARE,
        targetValue = 200
    )

    val EFFICIENT = Achievement(
        id = "efficient",
        name = "Efficient",
        description = "Reach level 5 with less than 100 pieces",
        icon = "🎯",
        category = AchievementCategory.SKILL,
        rarity = AchievementRarity.EPIC,
        targetValue = 1,  // Special: one-time achievement
        isSecret = true
    )

    // SURVIVAL Achievements
    val SURVIVOR = Achievement(
        id = "survivor",
        name = "Survivor",
        description = "Recover after filling 18+ rows",
        icon = "🛡️",
        category = AchievementCategory.SURVIVAL,
        rarity = AchievementRarity.RARE,
        targetValue = 1
    )

    val PHOENIX = Achievement(
        id = "phoenix",
        name = "Phoenix",
        description = "Score 5000+ after near-death",
        icon = "🔄",
        category = AchievementCategory.SURVIVAL,
        rarity = AchievementRarity.EPIC,
        targetValue = 1,
        isSecret = true
    )

    val UNSTOPPABLE = Achievement(
        id = "unstoppable",
        name = "Unstoppable",
        description = "Play 10 games in a row",
        icon = "💪",
        category = AchievementCategory.SURVIVAL,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 10
    )

    // SPEED Achievements
    val QUICK_START = Achievement(
        id = "quick_start",
        name = "Quick Start",
        description = "Reach Level 5 in under 2 minutes",
        icon = "⚡",
        category = AchievementCategory.SPEED,
        rarity = AchievementRarity.RARE,
        targetValue = 1,
        isSecret = true
    )

    val SPEEDRUNNER = Achievement(
        id = "speedrunner",
        name = "Speedrunner",
        description = "Clear 40 lines in under 3 minutes",
        icon = "🏃",
        category = AchievementCategory.SPEED,
        rarity = AchievementRarity.EPIC,
        targetValue = 1,
        isSecret = true
    )

    val MARATHON_RUNNER = Achievement(
        id = "marathon_runner",
        name = "Marathon Runner",
        description = "Play for 10 minutes without dying",
        icon = "⏰",
        category = AchievementCategory.SPEED,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 1
    )


    val SPRINT_BEGINNER = Achievement(
        id = "sprint_beginner",
        name = "Sprint Beginner",
        description = "Complete Sprint 40L in under 3 minutes",
        icon = "🏃",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.COMMON,
        targetValue = 180  // 3 minutes in seconds
    )

    val SPRINT_SPEEDSTER = Achievement(
        id = "sprint_speedster",
        name = "Sprint Speedster",
        description = "Complete Sprint 40L in under 2 minutes",
        icon = "⚡",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.RARE,
        targetValue = 120  // 2 minutes
    )

    val SPRINT_LIGHTNING = Achievement(
        id = "sprint_lightning",
        name = "Lightning Sprint",
        description = "Complete Sprint 40L in under 90 seconds",
        icon = "⚡",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.EPIC,
        targetValue = 90
    )

    val SPRINT_GOD = Achievement(
        id = "sprint_god",
        name = "Sprint God",
        description = "Complete Sprint 40L in under 60 seconds",
        icon = "👑",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 60,
        isSecret = true
    )

    // ULTRA 2 MIN Achievements
    val ULTRA_ROOKIE = Achievement(
        id = "ultra_rookie",
        name = "Ultra Rookie",
        description = "Score 5,000 points in Ultra 2 Min",
        icon = "⏱️",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.COMMON,
        targetValue = 5000
    )

    val ULTRA_PRO = Achievement(
        id = "ultra_pro",
        name = "Ultra Pro",
        description = "Score 15,000 points in Ultra 2 Min",
        icon = "💪",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.RARE,
        targetValue = 15000
    )

    val ULTRA_MASTER = Achievement(
        id = "ultra_master",
        name = "Ultra Master",
        description = "Score 30,000 points in Ultra 2 Min",
        icon = "🔥",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.EPIC,
        targetValue = 30000
    )

    val ULTRA_LEGEND = Achievement(
        id = "ultra_legend",
        name = "Ultra Legend",
        description = "Score 50,000 points in Ultra 2 Min",
        icon = "👑",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 50000,
        isSecret = true
    )

    // ZEN MODE Achievements
    val ZEN_PEACEFUL = Achievement(
        id = "zen_peaceful",
        name = "Peaceful Mind",
        description = "Play Zen Mode for 5 minutes",
        icon = "🧘",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.COMMON,
        targetValue = 300  // 5 minutes
    )

    val ZEN_MEDITATIVE = Achievement(
        id = "zen_meditative",
        name = "Meditative State",
        description = "Play Zen Mode for 15 minutes",
        icon = "🕉️",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.RARE,
        targetValue = 900  // 15 minutes
    )

    val ZEN_ENLIGHTENED = Achievement(
        id = "zen_enlightened",
        name = "Enlightened",
        description = "Place 500 pieces in Zen Mode",
        icon = "✨",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.EPIC,
        targetValue = 500
    )

    val ZEN_NIRVANA = Achievement(
        id = "zen_nirvana",
        name = "Nirvana",
        description = "Clear 100 lines in single Zen session",
        icon = "🌟",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 100
    )

    // CHALLENGE MODE Achievements
    val CHALLENGE_ACCEPTED = Achievement(
        id = "challenge_accepted",
        name = "Challenge Accepted",
        description = "Beat Challenge Mode (reach 5000 score)",
        icon = "💪",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.RARE,
        targetValue = 5000
    )

    val CHALLENGE_WARRIOR = Achievement(
        id = "challenge_warrior",
        name = "Challenge Warrior",
        description = "Reach Level 15 in Challenge Mode",
        icon = "⚔️",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.EPIC,
        targetValue = 15
    )

    val CHALLENGE_CONQUEROR = Achievement(
        id = "challenge_conqueror",
        name = "Challenge Conqueror",
        description = "Score 20,000 in Challenge Mode",
        icon = "🛡️",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 20000,
        isSecret = true
    )

    // COUNTDOWN MODE Achievements
    val COUNTDOWN_SURVIVOR = Achievement(
        id = "countdown_survivor",
        name = "Time Survivor",
        description = "Survive 5 minutes in Countdown Mode",
        icon = "⏳",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.COMMON,
        targetValue = 300  // 5 minutes
    )

    val COUNTDOWN_ENDURANCE = Achievement(
        id = "countdown_endurance",
        name = "Time Endurance",
        description = "Survive 10 minutes in Countdown Mode",
        icon = "⌛",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.RARE,
        targetValue = 600  // 10 minutes
    )

    val COUNTDOWN_IMMORTAL = Achievement(
        id = "countdown_immortal",
        name = "Time Immortal",
        description = "Survive 15 minutes in Countdown Mode",
        icon = "♾️",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.EPIC,
        targetValue = 900  // 15 minutes
    )

    val COUNTDOWN_MASTER = Achievement(
        id = "countdown_master",
        name = "Time Master",
        description = "Clear 50+ lines in Countdown Mode",
        icon = "🎯",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 50
    )

    // CHEESE MODE Achievements
    val CHEESE_DIGGER = Achievement(
        id = "cheese_digger",
        name = "Cheese Digger",
        description = "Clear all cheese lines (10 lines)",
        icon = "🧀",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.COMMON,
        targetValue = 10
    )

    val CHEESE_EXCAVATOR = Achievement(
        id = "cheese_excavator",
        name = "Cheese Excavator",
        description = "Beat Cheese Mode without game over",
        icon = "⛏️",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.RARE,
        targetValue = 1
    )

    val CHEESE_MASTER = Achievement(
        id = "cheese_master",
        name = "Cheese Master",
        description = "Score 5,000+ in Cheese Mode",
        icon = "🏆",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.EPIC,
        targetValue = 5000
    )

    val CHEESE_DESTROYER = Achievement(
        id = "cheese_destroyer",
        name = "Cheese Destroyer",
        description = "Clear cheese in under 2 minutes",
        icon = "💥",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 120,  // 2 minutes
        isSecret = true
    )

    // INVISIBLE MODE Achievements
    val INVISIBLE_BRAVE = Achievement(
        id = "invisible_brave",
        name = "Brave Soul",
        description = "Clear 10 lines in Invisible Mode",
        icon = "👻",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.COMMON,
        targetValue = 10
    )

    val INVISIBLE_MEMORY = Achievement(
        id = "invisible_memory",
        name = "Memory Master",
        description = "Clear 25 lines in Invisible Mode",
        icon = "🧠",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.RARE,
        targetValue = 25
    )

    val INVISIBLE_PSYCHIC = Achievement(
        id = "invisible_psychic",
        name = "Psychic Player",
        description = "Score 10,000+ in Invisible Mode",
        icon = "🔮",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.EPIC,
        targetValue = 10000
    )

    val INVISIBLE_GOD = Achievement(
        id = "invisible_god",
        name = "Invisible God",
        description = "Reach Level 10 in Invisible Mode",
        icon = "👁️",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 10,
        isSecret = true
    )

    // RISING TIDE Achievements
    val TIDE_SAILOR = Achievement(
        id = "tide_sailor",
        name = "Tide Sailor",
        description = "Survive 10 waves in Rising Tide",
        icon = "🌊",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.COMMON,
        targetValue = 10
    )

    val TIDE_CAPTAIN = Achievement(
        id = "tide_captain",
        name = "Tide Captain",
        description = "Survive 20 waves in Rising Tide",
        icon = "⛵",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.RARE,
        targetValue = 20
    )

    val TIDE_ADMIRAL = Achievement(
        id = "tide_admiral",
        name = "Tide Admiral",
        description = "Survive 30 waves in Rising Tide",
        icon = "🚢",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.EPIC,
        targetValue = 30
    )

    val TIDE_POSEIDON = Achievement(
        id = "tide_poseidon",
        name = "Poseidon",
        description = "Survive 50 waves in Rising Tide",
        icon = "🔱",
        category = AchievementCategory.MODE,
        rarity = AchievementRarity.LEGENDARY,
        targetValue = 50,
        isSecret = true
    )

    /**
     * Get all achievements as a list
     */
    fun getAllAchievements(): List<Achievement> {
        return listOf(
            // Score
            BRONZE_SCORER, SILVER_SCORER, GOLD_SCORER, DIAMOND_SCORER, LEGEND,
            // Level
            BEGINNER, GETTING_HOT, ON_FIRE, MASTER, GRANDMASTER,
            // Lines
            FIRST_BLOOD, TETRIS_MASTER, COMBO_KING, CENTURY, LINE_MASTER,
            // Skill
            HARD_DROPPER, ROTATION_MASTER, EFFICIENT,
            // Survival
            SURVIVOR, PHOENIX, UNSTOPPABLE,
            // Speed
            QUICK_START, SPEEDRUNNER, MARATHON_RUNNER,
            // MODE - Sprint 40L
            SPRINT_BEGINNER, SPRINT_SPEEDSTER, SPRINT_LIGHTNING, SPRINT_GOD,
            // MODE - Ultra 2 Min
            ULTRA_ROOKIE, ULTRA_PRO, ULTRA_MASTER, ULTRA_LEGEND,
            // MODE - Zen
            ZEN_PEACEFUL, ZEN_MEDITATIVE, ZEN_ENLIGHTENED, ZEN_NIRVANA,
            // MODE - Challenge
            CHALLENGE_ACCEPTED, CHALLENGE_WARRIOR, CHALLENGE_CONQUEROR,
            // MODE - Countdown
            COUNTDOWN_SURVIVOR, COUNTDOWN_ENDURANCE, COUNTDOWN_IMMORTAL, COUNTDOWN_MASTER,
            // MODE - Cheese
            CHEESE_DIGGER, CHEESE_EXCAVATOR, CHEESE_MASTER, CHEESE_DESTROYER,
            // MODE - Invisible
            INVISIBLE_BRAVE, INVISIBLE_MEMORY, INVISIBLE_PSYCHIC, INVISIBLE_GOD,
            // MODE - Rising Tide
            TIDE_SAILOR, TIDE_CAPTAIN, TIDE_ADMIRAL, TIDE_POSEIDON
        )
    }
}
