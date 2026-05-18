package com.mindmatrix.nimmaguru.data

object SeedData {
    val skills = listOf(
        SkillEntity(1, "Mathematics", "ಗಣಿತ", "Academic", "ಶೈಕ್ಷಣಿಕ"),
        SkillEntity(2, "Science", "ವಿಜ್ಞಾನ", "Academic", "ಶೈಕ್ಷಣಿಕ"),
        SkillEntity(3, "English", "ಇಂಗ್ಲಿಷ್", "Academic", "ಶೈಕ್ಷಣಿಕ"),
        SkillEntity(4, "Kannada", "ಕನ್ನಡ", "Academic", "ಶೈಕ್ಷಣಿಕ"),
        SkillEntity(5, "Carpentry", "ಬಡಗಿ ಕೆಲಸ", "Vocational", "ವೃತ್ತಿಪರ"),
        SkillEntity(6, "Computer Basics", "ಕಂಪ್ಯೂಟರ್ ಮೂಲಭೂತ", "Technical", "ತಾಂತ್ರಿಕ"),
        SkillEntity(7, "Agriculture", "ಕೃಷಿ", "Vocational", "ವೃತ್ತಿಪರ")
    )

    val villages = listOf(
        VillageEntity(1, "Devanahalli", "ದೇವನಹಳ್ಳಿ", "Bangalore Rural", "ಬೆಂಗಳೂರು ಗ್ರಾಮೀಣ", "Devanahalli", "ದೇವನಹಳ್ಳಿ"),
        VillageEntity(2, "Nelamangala", "ನೆಲಮಂಗಲ", "Bangalore Rural", "ಬೆಂಗಳೂರು ಗ್ರಾಮೀಣ", "Nelamangala", "ನೆಲಮಂಗಲ"),
        VillageEntity(3, "Doddaballapura", "ದೊಡ್ಡಬಳ್ಳಾಪುರ", "Bangalore Rural", "ಬೆಂಗಳೂರು ಗ್ರಾಮೀಣ", "Doddaballapura", "ದೊಡ್ಡಬಳ್ಳಾಪುರ"),
        VillageEntity(4, "Hoskote", "ಹೊಸಕೋಟೆ", "Bangalore Rural", "ಬೆಂಗಳೂರು ಗ್ರಾಮೀಣ", "Hoskote", "ಹೊಸಕೋಟೆ")
    )
}
