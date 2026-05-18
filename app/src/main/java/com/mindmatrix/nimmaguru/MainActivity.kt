package com.mindmatrix.nimmaguru

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import com.mindmatrix.nimmaguru.ProfileStorage
import com.mindmatrix.nimmaguru.Profile
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NimmaGuruTheme {
                NimmaGuruAppScreen()
            }
        }
    }
}

@Composable
private fun ProfileScreen(t: (String, String) -> String, role: Role, onBack: () -> Unit) {
    val context = LocalContext.current
    val stored = ProfileStorage.getProfile(context)
    var editing by rememberSaveable { mutableStateOf<Boolean>(false) }
    var fullName by rememberSaveable { mutableStateOf<String>(stored.fullName) }
    var rollNumber by rememberSaveable { mutableStateOf<String>(stored.rollNumber) }
    var phone by rememberSaveable { mutableStateOf<String>(stored.phone) }
    var other by rememberSaveable { mutableStateOf<String>(stored.other) }

    SimpleScaffold(title = t("Profile", "ಪ್ರೊಫೈಲ್"), onBack = onBack) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Avatar((fullName.ifBlank { "U" }.take(1)).uppercase(), 88)
                    Spacer(Modifier.height(8.dp))
                    if (!editing) {
                        Text(fullName.ifBlank { t("No name set", "ಹೆಸರು ಸೆಟ್ ಆಗಲಿಲ್ಲ") }, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(rollNumber.ifBlank { t("No roll number", "ರೋಲ್ ಸಂಖ್ಯೆ ಇಲ್ಲ" ) }, color = Muted)
                        Spacer(Modifier.height(8.dp))
                        Text(t("Contact", "ಸಂಪರ್ಕ"))
                        Text(phone.ifBlank { t("Not provided", "ಪ್ರದಾನವಾಗಿಲ್ಲ") }, color = Muted)
                        Spacer(Modifier.height(8.dp))
                        Text(t("Other details", "ಇತರೆ ವಿವರಗಳು"))
                        Text(other.ifBlank { t("None", "ಯಾವುದೂ ಇಲ್ಲ") }, color = Muted)
                        Spacer(Modifier.height(12.dp))
                        OutlinedButton(onClick = { editing = true }) { Text(t("Edit", "ತಿದ್ದು")) }
                    } else {
                        OutlinedTextField(value = fullName, onValueChange = { v -> fullName = v }, label = { Text(t("Full name", "ಪೂರ್ಣ ಹೆಸರು")) }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = rollNumber, onValueChange = { v -> rollNumber = v }, label = { Text(t("Roll number", "ರೋಲ್ ಸಂಖ್ಯೆ")) }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = phone, onValueChange = { v -> phone = v.filter { ch -> ch.isDigit() }.take(10) }, label = { Text(t("Contact", "ಸಂಪರ್ಕ")) }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = other, onValueChange = { v -> other = v }, label = { Text(t("Other details", "ಇತರೆ ವಿವರಗಳು")) }, modifier = Modifier.fillMaxWidth(), minLines = 2)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = {
                                // sanitize and save
                                val cleanedPhone = phone.filter { it.isDigit() }.take(10)
                                val profile = Profile(fullName.trim(), rollNumber.trim(), cleanedPhone, other.trim())
                                ProfileStorage.saveProfile(context, profile)
                                editing = false
                            }) { Text(t("Save", "ಉಳಿಸಿ")) }
                            OutlinedButton(onClick = {
                                // revert changes
                                val r = ProfileStorage.getProfile(context)
                                fullName = r.fullName
                                rollNumber = r.rollNumber
                                phone = r.phone
                                other = r.other
                                editing = false
                            }) { Text(t("Cancel", "ರದ್ದು")) }
                        }
                    }
                }
            }
        }
    }
}

private val GuruOrange = Color(0xFFFF6B35)
private val DeepOrange = Color(0xFFE85A2A)
private val StudentTeal = Color(0xFF26A69A)
private val SkyBlue = Color(0xFF2E86DE)
private val AppBg = Color(0xFFF5F7FA)
private val Ink = Color(0xFF212121)
private val Muted = Color(0xFF6B7280)
private val Success = Color(0xFF2E7D32)

@Composable
private fun NimmaGuruTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = androidx.compose.material3.lightColorScheme(
            primary = GuruOrange,
            secondary = StudentTeal,
            background = AppBg,
            surface = Color.White,
            onPrimary = Color.White,
            onSurface = Ink
        ),
        content = content
    )
}

data class Guru(
    val id: Long,
    val name: String,
    val nameKn: String,
    val age: Int,
    val phone: String,
    val village: String,
    val villageKn: String,
    val bio: String,
    val bioKn: String,
    val experience: String,
    val skills: List<Skill>,
    val rating: Float,
    val reviews: Int,
    val initials: String
)

data class Skill(val id: Long, val name: String, val nameKn: String, val category: String)
data class Student(val id: Long, val name: String, val grade: String, val village: String, val phone: String)
data class MentorshipClass(
    val id: Long,
    val guruId: Long,
    val skill: Skill,
    val title: String,
    val titleKn: String,
    val description: String,
    val descriptionKn: String,
    val dateLabel: String,
    val startTime: String,
    val endTime: String,
    val location: String,
    val locationKn: String,
    val maxStudents: Int,
    val enrolled: Int,
    val status: String
)

private val skills = listOf(
    Skill(1, "Mathematics", "ಗಣಿತ", "Academic"),
    Skill(2, "Science", "ವಿಜ್ಞಾನ", "Academic"),
    Skill(3, "English", "ಇಂಗ್ಲಿಷ್", "Academic"),
    Skill(4, "Kannada", "ಕನ್ನಡ", "Academic"),
    Skill(5, "Carpentry", "ಬಡಗಿ ಕೆಲಸ", "Vocational"),
    Skill(6, "Computer Basics", "ಕಂಪ್ಯೂಟರ್ ಮೂಲಭೂತ", "Technical"),
    Skill(7, "Agriculture", "ಕೃಷಿ", "Vocational")
)

private val seededGurus = listOf(
    Guru(1, "Shankar Rao", "ಶಂಕರ ರಾವ್", 67, "9876543210", "Devanahalli", "ದೇವನಹಳ್ಳಿ", "Retired mathematics teacher who helps high-school students build confidence through weekend problem solving.", "ವಾರಾಂತ್ಯದ ಸಮಸ್ಯೆ ಪರಿಹಾರದ ಮೂಲಕ ವಿದ್ಯಾರ್ಥಿಗಳಿಗೆ ಆತ್ಮವಿಶ್ವಾಸ ಬೆಳೆಸುವ ನಿವೃತ್ತ ಗಣಿತ ಶಿಕ್ಷಕರು.", "35 years in government high school education", listOf(skills[0], skills[1]), 4.9f, 42, "SR"),
    Guru(2, "Meera Kulkarni", "ಮೀರಾ ಕುಲಕರ್ಣಿ", 63, "9876501234", "Nelamangala", "ನೆಲಮಂಗಲ", "Former engineer teaching computer basics, typing, and simple programming to rural learners.", "ಗ್ರಾಮೀಣ ಕಲಿಯುವವರಿಗೆ ಕಂಪ್ಯೂಟರ್ ಮೂಲಭೂತ, ಟೈಪಿಂಗ್ ಮತ್ತು ಸರಳ ಪ್ರೋಗ್ರಾಮಿಂಗ್ ಕಲಿಸುವ ಮಾಜಿ ಇಂಜಿನಿಯರ್.", "28 years in public works and training", listOf(skills[5], skills[1]), 4.8f, 31, "MK"),
    Guru(3, "Basavaraj Patil", "ಬಸವರಾಜ್ ಪಾಟೀಲ್", 71, "9988776655", "Hoskote", "ಹೊಸಕೋಟೆ", "Master carpenter who mentors students in measurements, tools, safety, and practical craft.", "ಮಾಪನ, ಉಪಕರಣ, ಸುರಕ್ಷತೆ ಮತ್ತು ಪ್ರಾಯೋಗಿಕ ಕೈಗಾರಿಕೆಯಲ್ಲಿ ವಿದ್ಯಾರ್ಥಿಗಳಿಗೆ ಮಾರ್ಗದರ್ಶನ ನೀಡುವ ಹಿರಿಯ ಬಡಗಿ.", "45 years as village craftsman", listOf(skills[4]), 4.7f, 26, "BP"),
    Guru(4, "Lakshmi Amma", "ಲಕ್ಷ್ಮಿ ಅಮ್ಮ", 69, "9123456789", "Doddaballapura", "ದೊಡ್ಡಬಳ್ಳಾಪುರ", "Kannada and social studies mentor with a gentle reading circle for middle-school children.", "ಮಧ್ಯಮಿಕ ವಿದ್ಯಾರ್ಥಿಗಳಿಗೆ ಓದು ವಲಯ ನಡೆಸುವ ಕನ್ನಡ ಮತ್ತು ಸಮಾಜ ಅಧ್ಯಯನ ಮಾರ್ಗದರ್ಶಕಿ.", "32 years as Kannada teacher", listOf(skills[3]), 4.9f, 38, "LA")
)

private val seededClasses = listOf(
    MentorshipClass(1, 1, skills[0], "Algebra Confidence Circle", "ಬೀಜಗಣಿತ ಅಭ್ಯಾಸ ವಲಯ", "Practice equations, word problems, and exam shortcuts in a small peer group.", "ಸಮೀಕರಣಗಳು, ಪದ ಸಮಸ್ಯೆಗಳು ಮತ್ತು ಪರೀಕ್ಷಾ ಸಲಹೆಗಳನ್ನು ಸಣ್ಣ ಗುಂಪಿನಲ್ಲಿ ಅಭ್ಯಾಸಿಸಿ.", "Sat, May 09", "10:00", "12:00", "Samudaya Bhavana", "ಸಮುದಾಯ ಭವನ", 15, 9, "Scheduled"),
    MentorshipClass(2, 2, skills[5], "Computer Basics for Beginners", "ಆರಂಭಿಕರಿಗೆ ಕಂಪ್ಯೂಟರ್ ಮೂಲಭೂತ", "Learn keyboard use, file handling, and safe phone-to-computer sharing.", "ಕೀಬೋರ್ಡ್ ಬಳಕೆ, ಫೈಲ್ ನಿರ್ವಹಣೆ ಮತ್ತು ಸುರಕ್ಷಿತ ಹಂಚಿಕೆ ಕಲಿಯಿರಿ.", "Sun, May 10", "09:30", "11:30", "Village Library", "ಗ್ರಾಮ ಗ್ರಂಥಾಲಯ", 12, 10, "Scheduled"),
    MentorshipClass(3, 3, skills[4], "Measure and Make: Wood Craft", "ಮಾಪಿಸಿ ಮಾಡಿ: ಮರದ ಕಲೆ", "Hands-on introduction to measuring, marking, and safe tool handling.", "ಮಾಪನ, ಗುರುತು ಹಾಕುವಿಕೆ ಮತ್ತು ಸುರಕ್ಷಿತ ಉಪಕರಣ ಬಳಕೆಯ ಪ್ರಾಯೋಗಿಕ ಪರಿಚಯ.", "Sat, May 16", "14:00", "16:00", "Skill Center", "ಕೌಶಲ್ಯ ಕೇಂದ್ರ", 10, 6, "Scheduled"),
    MentorshipClass(4, 4, skills[3], "Kannada Reading Sabha", "ಕನ್ನಡ ಓದು ಸಭೆ", "Read short stories aloud and discuss vocabulary with Lakshmi Amma.", "ಸಣ್ಣ ಕಥೆಗಳನ್ನು ಓದಿ ಪದಸಂಪತ್ತಿ ಬಗ್ಗೆ ಚರ್ಚಿಸಿ.", "Sun, May 17", "10:00", "11:30", "Panchayat Hall", "ಪಂಚಾಯತ್ ಹಾಲ್", 18, 14, "Scheduled")
)

private val seededStudents = listOf(
    Student(1, "Asha", "8th Standard", "Devanahalli", "9000011111"),
    Student(2, "Kiran", "9th Standard", "Hoskote", "9000022222"),
    Student(3, "Pooja", "7th Standard", "Nelamangala", "9000033333")
)

private enum class AppRoute { Splash, Language, UserType, StudentHome, Profile, Search, GuruProfile, ClassDetails, Calendar, MyClasses, Appreciation, GuruHome, EditGuru, CreateClass, GuruClasses, Students }
private enum class Role { Student, Guru }
private enum class Language { English, Kannada }

@Composable
private fun NimmaGuruAppScreen() {
    var route by rememberSaveable { mutableStateOf(AppRoute.Splash) }
    var role by rememberSaveable { mutableStateOf(Role.Student) }
    var language by rememberSaveable { mutableStateOf(Language.English) }
    var showLogoutDialog by rememberSaveable { mutableStateOf(false) }
    var pendingLogoutRole by rememberSaveable { mutableStateOf<Role?>(null) }
    var selectedGuruId by rememberSaveable { mutableStateOf(1L) }
    var selectedClassId by rememberSaveable { mutableStateOf(1L) }
    val enrolled = remember { mutableStateListOf<Long>() }
    val createdClasses = remember { mutableStateListOf<MentorshipClass>() }
    val allClasses = seededClasses + createdClasses
    val t = { en: String, kn: String -> if (language == Language.Kannada) kn else en }

    when (route) {
        AppRoute.Splash -> SplashScreen(t) { route = AppRoute.Language }
        AppRoute.Language -> LanguageScreen(
            selected = language,
            onChoose = {
                language = it
                route = AppRoute.UserType
            },
            t = t
        )
        AppRoute.UserType -> UserTypeScreen(
            t = t,
            onStudent = {
                role = Role.Student
                route = AppRoute.StudentHome
            },
            onGuru = {
                role = Role.Guru
                route = AppRoute.GuruHome
            }
        )
        AppRoute.StudentHome -> StudentHomeScreen(
            t = t,
            language = language,
            classes = allClasses,
            enrolled = enrolled,
            onSearch = { route = AppRoute.Search },
            onCalendar = { route = AppRoute.Calendar },
            onGuru = { selectedGuruId = it; route = AppRoute.GuruProfile },
            onClass = { selectedClassId = it; route = AppRoute.ClassDetails },
            onMyClasses = { route = AppRoute.MyClasses },
            onLanguage = { route = AppRoute.Language },
            onLogout = {
                pendingLogoutRole = Role.Student
                showLogoutDialog = true
            },
            onProfile = { route = AppRoute.Profile }
        )
        AppRoute.Search -> SearchScreen(t, language, onBack = { route = AppRoute.StudentHome }, onGuru = { selectedGuruId = it; route = AppRoute.GuruProfile })
        AppRoute.GuruProfile -> GuruProfileScreen(t, language, guruId = selectedGuruId, classes = allClasses, onBack = { route = AppRoute.StudentHome }, onClass = { selectedClassId = it; route = AppRoute.ClassDetails })
        AppRoute.ClassDetails -> ClassDetailsScreen(t, language, selectedClassId, allClasses, enrolled, onBack = { route = AppRoute.StudentHome }, onGuru = { selectedGuruId = it; route = AppRoute.GuruProfile })
        AppRoute.Calendar -> CalendarScreen(t, language, allClasses, onBack = { route = AppRoute.StudentHome }, onClass = { selectedClassId = it; route = AppRoute.ClassDetails })
        AppRoute.MyClasses -> MyClassesScreen(t, language, allClasses.filter { it.id in enrolled }, onBack = { route = AppRoute.StudentHome }, onClass = { selectedClassId = it; route = AppRoute.ClassDetails }, onAppreciate = { selectedClassId = it; route = AppRoute.Appreciation })
        AppRoute.Appreciation -> AppreciationScreen(t, language, selectedClassId, allClasses, onBack = { route = AppRoute.MyClasses })
        AppRoute.GuruHome -> GuruHomeScreen(t, language, allClasses, onCreate = { route = AppRoute.CreateClass }, onEdit = { route = AppRoute.EditGuru }, onClasses = { route = AppRoute.GuruClasses }, onStudents = { selectedClassId = it; route = AppRoute.Students }, onProfile = { route = AppRoute.Profile }, onLanguage = { route = AppRoute.Language }, onLogout = {
            pendingLogoutRole = Role.Guru
            showLogoutDialog = true
        })
        AppRoute.EditGuru -> EditGuruScreen(t, language, onBack = { route = AppRoute.GuruHome })
        AppRoute.CreateClass -> CreateClassScreen(t, language, onBack = { route = AppRoute.GuruHome }, onCreate = {
            createdClasses.add(it.copy(id = 100L + createdClasses.size, guruId = 1))
            route = AppRoute.GuruClasses
        })
        AppRoute.GuruClasses -> GuruClassesScreen(t, language, allClasses, onBack = { route = AppRoute.GuruHome }, onStudents = { selectedClassId = it; route = AppRoute.Students }, onClass = { selectedClassId = it; route = AppRoute.ClassDetails })
        AppRoute.Students -> EnrolledStudentsScreen(t, selectedClassId, allClasses, onBack = { route = AppRoute.GuruClasses })
        AppRoute.Profile -> ProfileScreen(t = t, role = role, onBack = { route = if (role == Role.Student) AppRoute.StudentHome else AppRoute.GuruHome })
    }

    if (showLogoutDialog && pendingLogoutRole != null) {
        LogoutConfirmationDialog(
            t = t,
            role = pendingLogoutRole ?: Role.Student,
            onConfirm = {
                showLogoutDialog = false
                pendingLogoutRole = null
                route = AppRoute.UserType
            },
            onDismiss = {
                showLogoutDialog = false
                pendingLogoutRole = null
            }
        )
    }
}

@Composable
private fun SplashScreen(t: (String, String) -> String, onContinue: () -> Unit) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFFFFF3E0), Color(0xFFE0F7FA)))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
            LogoMark(size = 128)
            Text("Nimma Guru", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("ನಿಮ್ಮ ಗುರು", fontSize = 28.sp, color = Ink)
            Text(t("Connecting Knowledge, Building Communities", "ಜ್ಞಾನ ಸಂಪರ್ಕಿಸಿ, ಸಮುದಾಯ ಕಟ್ಟೋಣ"), color = Muted)
            Spacer(Modifier.height(32.dp))
            Button(onClick = onContinue) { Text(t("Start", "ಪ್ರಾರಂಭಿಸಿ")) }
        }
    }
}

@Composable
private fun LanguageScreen(selected: Language, onChoose: (Language) -> Unit, t: (String, String) -> String) {
    SimpleScaffold(title = t("Select Language", "ಭಾಷೆ ಆಯ್ಕೆಮಾಡಿ")) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            LanguageCard("English", "Continue in English", selected == Language.English) { onChoose(Language.English) }
            LanguageCard("ಕನ್ನಡ", "ಕನ್ನಡದಲ್ಲಿ ಮುಂದುವರಿಸಿ", selected == Language.Kannada) { onChoose(Language.Kannada) }
            Text(t("You can change this anytime from the app menu.", "ನೀವು ಇದನ್ನು ನಂತರ ಮೆನುಯಿಂದ ಬದಲಾಯಿಸಬಹುದು."), color = Muted)
        }
    }
}

@Composable
private fun LanguageCard(title: String, subtitle: String, selected: Boolean, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = if (selected) Color(0xFFFFF3E0) else Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Language, null, tint = GuruOrange, modifier = Modifier.size(36.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text(subtitle, color = Muted)
            }
        }
    }
}

@Composable
private fun UserTypeScreen(t: (String, String) -> String, onStudent: () -> Unit, onGuru: () -> Unit) {
    SimpleScaffold(title = t("Welcome", "ಸ್ವಾಗತ")) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            RoleCard(Icons.Default.School, t("I am a Student", "ನಾನು ವಿದ್ಯಾರ್ಥಿ"), t("Find mentors and free weekend classes", "ಮಾರ್ಗದರ್ಶಕರು ಮತ್ತು ಉಚಿತ ತರಗತಿಗಳನ್ನು ಹುಡುಕಿ"), StudentTeal, onStudent)
            RoleCard(Icons.Default.Person, t("I am a Guru", "ನಾನು ಗುರು"), t("Share skills with local students", "ಸ್ಥಳೀಯ ವಿದ್ಯಾರ್ಥಿಗಳೊಂದಿಗೆ ಕೌಶಲ್ಯ ಹಂಚಿಕೊಳ್ಳಿ"), GuruOrange, onGuru)
        }
    }
}

@Composable
private fun RoleCard(icon: ImageVector, title: String, subtitle: String, color: Color, onClick: () -> Unit) {
    Card(onClick = onClick, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .background(Brush.horizontalGradient(listOf(color, color.copy(alpha = 0.75f))))
                .padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(52.dp))
            Spacer(Modifier.width(16.dp))
            Column {
                Text(title, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(subtitle, color = Color.White.copy(alpha = 0.92f))
            }
        }
    }
}

@Composable
private fun StudentHomeScreen(
    t: (String, String) -> String,
    language: Language,
    classes: List<MentorshipClass>,
    enrolled: List<Long>,
    onSearch: () -> Unit,
    onCalendar: () -> Unit,
    onGuru: (Long) -> Unit,
    onClass: (Long) -> Unit,
    onMyClasses: () -> Unit,
    onLanguage: () -> Unit,
    onLogout: () -> Unit,
    onProfile: () -> Unit
) {
    var selectedSkillId by rememberSaveable { mutableStateOf<Long?>(null) }
    val filteredGurus = seededGurus
        .filter { selectedSkillId == null || it.skills.any { skill -> skill.id == selectedSkillId } }
        .sortedByDescending { it.rating }
    val filteredClasses = classes.filter { selectedSkillId == null || it.skill.id == selectedSkillId }

    Scaffold(
        containerColor = AppBg,
        topBar = { TopBar(t("Nimma Guru", "ನಿಮ್ಮ ಗುರು"), showLogout = true, onLogout = onLogout, logoutText = t("Logout", "ಲಾಗ್ ಔಟ್"), actions = {
            IconButton(onClick = onLanguage) { Icon(Icons.Default.Language, null) }
            IconButton(onClick = onProfile) { Icon(Icons.Default.Person, null) }
        }) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(true, onClick = {}, icon = { Icon(Icons.Default.Home, null) }, label = { Text(t("Home", "ಮುಖಪುಟ")) })
                NavigationBarItem(false, onClick = onSearch, icon = { Icon(Icons.Default.Search, null) }, label = { Text(t("Search", "ಹುಡುಕಿ")) })
                NavigationBarItem(false, onClick = onMyClasses, icon = { Icon(Icons.Default.School, null) }, label = { Text(t("Classes", "ತರಗತಿಗಳು")) })
            }
        },
        floatingActionButton = { ExtendedFloatingActionButton(onClick = onCalendar, icon = { Icon(Icons.Default.CalendarMonth, null) }, text = { Text(t("Calendar", "ಕ್ಯಾಲೆಂಡರ್")) }) }
    ) { padding ->
        LazyColumn(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            item { SearchBox(t("Search mentors by skill, name, village", "ಕೌಶಲ್ಯ, ಹೆಸರು, ಗ್ರಾಮದಿಂದ ಹುಡುಕಿ"), onSearch) }
            item { SectionTitle(t("Browse by Subject", "ವಿಷಯದಿಂದ ನೋಡಿ")) }
            item {
                SkillRow(language, selectedSkill = selectedSkillId) { tappedSkillId ->
                    selectedSkillId = if (selectedSkillId == tappedSkillId) null else tappedSkillId
                }
            }
            item { SectionTitle(t("Top Rated Gurus", "ಉತ್ತಮ ಗುರುಗಳು")) }
            if (filteredGurus.isEmpty()) {
                item { EmptyState(t("No gurus found for this subject", "ಈ ವಿಷಯಕ್ಕೆ ಗುರುಗಳು ದೊರೆಯಲಿಲ್ಲ")) }
            } else {
                items(filteredGurus) { GuruCard(it, language, onGuru) }
            }
            item { SectionTitle(t("Upcoming Classes", "ಮುಂದಿನ ತರಗತಿಗಳು")) }
            if (filteredClasses.isEmpty()) {
                item { EmptyState(t("No classes found for this subject", "ಈ ವಿಷಯಕ್ಕೆ ತರಗತಿಗಳು ದೊರೆಯಲಿಲ್ಲ")) }
            } else {
                items(filteredClasses) { ClassCard(it, language, enrolled = it.id in enrolled, onClick = { onClass(it.id) }) }
            }
        }
    }
}

@Composable
private fun SearchScreen(t: (String, String) -> String, language: Language, onBack: () -> Unit, onGuru: (Long) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    var filter by rememberSaveable { mutableStateOf("All") }
    val filtered = seededGurus.filter { guru ->
        val source = listOf(guru.name, guru.nameKn, guru.village, guru.villageKn, guru.skills.joinToString { it.name + it.nameKn }).joinToString(" ")
        query.isBlank() || source.contains(query, ignoreCase = true)
    }.let { list -> if (filter == "Rating") list.sortedByDescending { it.rating } else list }

    SimpleScaffold(title = t("Search Gurus", "ಗುರುಗಳನ್ನು ಹುಡುಕಿ"), onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    trailingIcon = { Icon(Icons.Default.FilterList, null) },
                    label = { Text(t("Search by skill, name, or village", "ಕೌಶಲ್ಯ, ಹೆಸರು ಅಥವಾ ಗ್ರಾಮ")) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("All", "Skill", "Village", "Rating").forEach {
                        FilterChip(filter == it, onClick = { filter = it }, label = { Text(it) })
                    }
                }
            }
            item { Text(t("${filtered.size} results found", "${filtered.size} ಫಲಿತಾಂಶಗಳು"), color = Muted) }
            items(filtered) { GuruCard(it, language, onGuru) }
            if (filtered.isEmpty()) item { EmptyState(t("No gurus found", "ಗುರುಗಳು ಕಂಡುಬಂದಿಲ್ಲ")) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GuruProfileScreen(t: (String, String) -> String, language: Language, guruId: Long, classes: List<MentorshipClass>, onBack: () -> Unit, onClass: (Long) -> Unit) {
    val guru = seededGurus.first { it.id == guruId }
    val context = LocalContext.current
    SimpleScaffold(title = if (language == Language.Kannada) guru.nameKn else guru.name, onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Avatar(guru.initials, 96)
                        Text(if (language == Language.Kannada) guru.nameKn else guru.name, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        Text("${guru.age} yrs • ${if (language == Language.Kannada) guru.villageKn else guru.village}", color = Muted)
                        RatingLine(guru.rating, guru.reviews)
                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${guru.phone}"))) }) {
                            Icon(Icons.Default.Call, null)
                            Spacer(Modifier.width(8.dp))
                            Text(t("Contact Guru", "ಗುರು ಸಂಪರ್ಕಿಸಿ"))
                        }
                    }
                }
            }
            item { SectionTitle(t("Skills", "ಕೌಶಲ್ಯಗಳು")) }
            item { FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) { guru.skills.forEach { AssistChip(onClick = {}, label = { Text(if (language == Language.Kannada) it.nameKn else it.name) }) } } }
            item { SectionTitle(t("About", "ಪರಿಚಯ")) }
            item { Text(if (language == Language.Kannada) guru.bioKn else guru.bio, color = Muted, lineHeight = 21.sp) }
            item { SectionTitle(t("Upcoming Classes", "ಮುಂದಿನ ತರಗತಿಗಳು")) }
            items(classes.filter { it.guruId == guru.id }) { ClassCard(it, language, false) { onClass(it.id) } }
            item { SectionTitle(t("Appreciations", "ಮೆಚ್ಚುಗೆಗಳು")) }
            item { AppreciationCard("Asha", t("Thank you for making algebra easy.", "ಬೀಜಗಣಿತ ಸುಲಭ ಮಾಡಿದಕ್ಕಾಗಿ ಧನ್ಯವಾದಗಳು."), 5f) }
        }
    }
}

@Composable
private fun ClassDetailsScreen(t: (String, String) -> String, language: Language, classId: Long, classes: List<MentorshipClass>, enrolled: MutableList<Long>, onBack: () -> Unit, onGuru: (Long) -> Unit) {
    val cls = classes.first { it.id == classId }
    val guru = seededGurus.first { it.id == cls.guruId }
    val isEnrolled = cls.id in enrolled
    SimpleScaffold(title = t("Class Details", "ತರಗತಿ ವಿವರ"), onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Card(shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(if (language == Language.Kannada) cls.titleKn else cls.title, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        AssistChip(onClick = {}, label = { Text(if (language == Language.Kannada) cls.skill.nameKn else cls.skill.name) })
                        InfoLine(Icons.Default.CalendarMonth, "${cls.dateLabel}, ${formatTime(cls.startTime)} - ${formatTime(cls.endTime)}")
                        InfoLine(Icons.Default.LocationOn, if (language == Language.Kannada) cls.locationKn else cls.location)
                        InfoLine(Icons.Default.Group, t("${cls.maxStudents - cls.enrolled} seats available of ${cls.maxStudents}", "${cls.maxStudents}ರಲ್ಲಿ ${cls.maxStudents - cls.enrolled} ಆಸನಗಳು ಲಭ್ಯ"))
                    }
                }
            }
            item {
                Card(onClick = { onGuru(guru.id) }, modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Avatar(guru.initials, 54)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(t("Taught by", "ಕಲಿಸುವವರು"), color = Muted)
                            Text(if (language == Language.Kannada) guru.nameKn else guru.name, fontWeight = FontWeight.Bold)
                        }
                        Icon(Icons.Default.Person, null, tint = GuruOrange)
                    }
                }
            }
            item { SectionTitle(t("Class Description", "ತರಗತಿ ವಿವರಣೆ")) }
            item { Text(if (language == Language.Kannada) cls.descriptionKn else cls.description, color = Muted, lineHeight = 21.sp) }
            item {
                Button(
                    onClick = { if (isEnrolled) enrolled.remove(cls.id) else enrolled.add(cls.id) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = isEnrolled || cls.enrolled < cls.maxStudents
                ) {
                    Text(if (isEnrolled) t("Unenroll", "ರದ್ದುಮಾಡಿ") else t("Enroll Now", "ಈಗ ಸೇರಿ"))
                }
            }
        }
    }
}

@Composable
private fun CalendarScreen(t: (String, String) -> String, language: Language, classes: List<MentorshipClass>, onBack: () -> Unit, onClass: (Long) -> Unit) {
    var selected by rememberSaveable { mutableStateOf(classes.first().dateLabel) }
    SimpleScaffold(title = t("Class Calendar", "ತರಗತಿ ಕ್ಯಾಲೆಂಡರ್"), onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            item { LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) { items(classes.map { it.dateLabel }.distinct()) { date -> FilterChip(selected == date, onClick = { selected = date }, label = { Text(date) }) } } }
            item { SectionTitle(t("Classes on $selected", "$selected ತರಗತಿಗಳು")) }
            items(classes.filter { it.dateLabel == selected }) { ClassCard(it, language, false) { onClass(it.id) } }
        }
    }
}

@Composable
private fun MyClassesScreen(t: (String, String) -> String, language: Language, classes: List<MentorshipClass>, onBack: () -> Unit, onClass: (Long) -> Unit, onAppreciate: (Long) -> Unit) {
    var tab by rememberSaveable { mutableStateOf(0) }
    SimpleScaffold(title = t("My Classes", "ನನ್ನ ತರಗತಿಗಳು"), onBack = onBack) {
        Column {
            TabRow(selectedTabIndex = tab) {
                Tab(tab == 0, onClick = { tab = 0 }, text = { Text(t("Upcoming", "ಮುಂದಿನ")) })
                Tab(tab == 1, onClick = { tab = 1 }, text = { Text(t("Completed", "ಮುಗಿದ")) })
            }
            LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (classes.isEmpty()) item { EmptyState(t("No enrolled classes yet", "ಇನ್ನೂ ತರಗತಿಗಳಿಲ್ಲ")) }
                items(classes) { cls ->
                    ClassCard(cls, language, enrolled = true) { onClass(cls.id) }
                    if (tab == 1) OutlinedButton(onClick = { onAppreciate(cls.id) }) { Text(t("Write Appreciation", "ಮೆಚ್ಚುಗೆ ಬರೆಯಿರಿ")) }
                }
            }
        }
    }
}

@Composable
private fun AppreciationScreen(t: (String, String) -> String, language: Language, classId: Long, classes: List<MentorshipClass>, onBack: () -> Unit) {
    val cls = classes.first { it.id == classId }
    val guru = seededGurus.first { it.id == cls.guruId }
    var message by rememberSaveable { mutableStateOf("") }
    var rating by remember { mutableFloatStateOf(5f) }
    SimpleScaffold(title = t("Write Appreciation", "ಮೆಚ್ಚುಗೆ ಬರೆಯಿರಿ"), onBack = onBack) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            GuruMini(guru, language)
            Text(t("Rate your experience", "ನಿಮ್ಮ ಅನುಭವಕ್ಕೆ ಮೌಲ್ಯ ನೀಡಿ"), fontWeight = FontWeight.Bold)
            Slider(value = rating, onValueChange = { rating = it }, valueRange = 1f..5f, steps = 3, colors = SliderDefaults.colors(thumbColor = GuruOrange, activeTrackColor = GuruOrange))
            Text("${rating.toInt()} / 5")
            OutlinedTextField(message, { message = it }, label = { Text(t("Write your message", "ನಿಮ್ಮ ಸಂದೇಶ ಬರೆಯಿರಿ")) }, minLines = 5, modifier = Modifier.fillMaxWidth())
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text(t("Submit Appreciation", "ಮೆಚ್ಚುಗೆ ಸಲ್ಲಿಸಿ")) }
        }
    }
}

@Composable
private fun GuruHomeScreen(t: (String, String) -> String, language: Language, classes: List<MentorshipClass>, onCreate: () -> Unit, onEdit: () -> Unit, onClasses: () -> Unit, onStudents: (Long) -> Unit, onProfile: () -> Unit, onLanguage: () -> Unit, onLogout: () -> Unit) {
    Scaffold(
        containerColor = AppBg,
        topBar = { TopBar(t("Guru Dashboard", "ಗುರು ಡ್ಯಾಶ್ಬೋರ್ಡ್"), showLogout = true, onLogout = onLogout, logoutText = t("Logout", "ಲಾಗ್ ಔಟ್"), actions = {
            IconButton(onClick = onLanguage) { Icon(Icons.Default.Language, null) }
            IconButton(onClick = onProfile) { Icon(Icons.Default.Person, null) }
        }) },
        floatingActionButton = { ExtendedFloatingActionButton(onClick = onCreate, icon = { Icon(Icons.Default.Add, null) }, text = { Text(t("Create Class", "ತರಗತಿ ರಚಿಸಿ")) }) }
    ) { padding ->
        LazyColumn(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item {
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                        Avatar("SR", 70)
                        Spacer(Modifier.width(14.dp))
                        Column(Modifier.weight(1f)) {
                            Text(t("Shankar Rao", "ಶಂಕರ ರಾವ್"), fontSize = 22.sp, fontWeight = FontWeight.Bold)
                            RatingLine(4.9f, 42)
                        }
                        IconButton(onClick = onEdit) { Icon(Icons.Default.Edit, null) }
                    }
                }
            }
            item { StatsRow(t, classes.size, classes.sumOf { it.enrolled }) }
            item { Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) { SectionTitle(t("Upcoming Classes", "ಮುಂದಿನ ತರಗತಿಗಳು")); Spacer(Modifier.weight(1f)); OutlinedButton(onClick = onClasses) { Text(t("View All", "ಎಲ್ಲಾ")) } } }
            items(classes.filter { it.guruId == 1L }) { ClassCard(it, language, false) { onStudents(it.id) } }
            item { SectionTitle(t("Recent Appreciations", "ಇತ್ತೀಚಿನ ಮೆಚ್ಚುಗೆಗಳು")) }
            item { AppreciationCard("Kiran", t("Guru explained every step patiently.", "ಗುರು ಪ್ರತಿಯೊಂದು ಹಂತವನ್ನೂ ಸಹನೆಯಿಂದ ವಿವರಿಸಿದರು."), 5f) }
        }
    }
}

@Composable
private fun EditGuruScreen(t: (String, String) -> String, language: Language, onBack: () -> Unit) {
    var name by rememberSaveable { mutableStateOf(if (language == Language.Kannada) "ಶಂಕರ ರಾವ್" else "Shankar Rao") }
    var phone by rememberSaveable { mutableStateOf("9876543210") }
    var village by rememberSaveable { mutableStateOf(if (language == Language.Kannada) "ದೇವನಹಳ್ಳಿ" else "Devanahalli") }
    var bio by rememberSaveable { mutableStateOf("") }
    SimpleScaffold(title = t("Edit Profile", "ಪ್ರೊಫೈಲ್ ತಿದ್ದು"), onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { Avatar("SR", 110) } }
            item { OutlinedTextField(name, { name = it }, label = { Text(t("Name", "ಹೆಸರು")) }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(phone, { phone = it.take(10) }, label = { Text(t("Phone Number", "ಫೋನ್ ಸಂಖ್ಯೆ")) }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(village, { village = it }, label = { Text(t("Village", "ಗ್ರಾಮ")) }, modifier = Modifier.fillMaxWidth()) }
            item { SectionTitle(t("Select Skills", "ಕೌಶಲ್ಯ ಆಯ್ಕೆಮಾಡಿ")) }
            item { SkillRow(language) {} }
            item { OutlinedTextField(bio, { bio = it }, label = { Text(t("Bio", "ಪರಿಚಯ")) }, minLines = 4, modifier = Modifier.fillMaxWidth()) }
            item { Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text(t("Save Profile", "ಪ್ರೊಫೈಲ್ ಉಳಿಸಿ")) } }
        }
    }
}

@Composable
private fun CreateClassScreen(t: (String, String) -> String, language: Language, onBack: () -> Unit, onCreate: (MentorshipClass) -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var location by rememberSaveable { mutableStateOf("Samudaya Bhavana") }
    var max by rememberSaveable { mutableStateOf("15") }
    var selectedSkill by rememberSaveable { mutableStateOf(skills.first().id) }
    SimpleScaffold(title = t("Create Class", "ತರಗತಿ ರಚಿಸಿ"), onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { OutlinedTextField(title, { title = it }, label = { Text(t("Class Title", "ತರಗತಿ ಶೀರ್ಷಿಕೆ")) }, modifier = Modifier.fillMaxWidth()) }
            item { SkillRow(language, selectedSkill = selectedSkill) { selectedSkill = it } }
            item { OutlinedTextField("Sat, May 23", {}, label = { Text(t("Weekend Date", "ವಾರಾಂತ್ಯ ದಿನಾಂಕ")) }, enabled = false, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField("10:00 - 12:00", {}, label = { Text(t("Time", "ಸಮಯ")) }, enabled = false, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(location, { location = it }, label = { Text(t("Location", "ಸ್ಥಳ")) }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(max, { max = it.filter(Char::isDigit).take(2) }, label = { Text(t("Maximum Students", "ಗರಿಷ್ಠ ವಿದ್ಯಾರ್ಥಿಗಳು")) }, modifier = Modifier.fillMaxWidth()) }
            item {
                Button(
                    onClick = {
                        val skill = skills.first { it.id == selectedSkill }
                        onCreate(MentorshipClass(0, 1, skill, title.ifBlank { "Weekend Mentorship" }, title.ifBlank { "ವಾರಾಂತ್ಯ ಮಾರ್ಗದರ್ಶನ" }, "Community mentorship class for local students.", "ಸ್ಥಳೀಯ ವಿದ್ಯಾರ್ಥಿಗಳಿಗೆ ಸಮುದಾಯ ಮಾರ್ಗದರ್ಶನ ತರಗತಿ.", "Sat, May 23", "10:00", "12:00", location, location, max.toIntOrNull() ?: 15, 0, "Scheduled"))
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text(t("Create Class", "ತರಗತಿ ರಚಿಸಿ")) }
            }
        }
    }
}

@Composable
private fun GuruClassesScreen(t: (String, String) -> String, language: Language, classes: List<MentorshipClass>, onBack: () -> Unit, onStudents: (Long) -> Unit, onClass: (Long) -> Unit) {
    var tab by rememberSaveable { mutableStateOf(0) }
    SimpleScaffold(title = t("My Classes", "ನನ್ನ ತರಗತಿಗಳು"), onBack = onBack) {
        Column {
            TabRow(tab) {
                listOf(t("Upcoming", "ಮುಂದಿನ"), t("Completed", "ಮುಗಿದ"), t("Cancelled", "ರದ್ದಾದ")).forEachIndexed { index, label ->
                    Tab(tab == index, onClick = { tab = index }, text = { Text(label) })
                }
            }
            LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(classes.filter { it.guruId == 1L }) { cls ->
                    ClassCard(cls, language, false) { onClass(cls.id) }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { onStudents(cls.id) }) { Text(t("View Students", "ವಿದ್ಯಾರ್ಥಿಗಳು")) }
                        OutlinedButton(onClick = {}) { Text(t("Edit", "ತಿದ್ದು")) }
                        OutlinedButton(onClick = {}) { Text(t("Cancel", "ರದ್ದು")) }
                    }
                }
            }
        }
    }
}

@Composable
private fun EnrolledStudentsScreen(t: (String, String) -> String, classId: Long, classes: List<MentorshipClass>, onBack: () -> Unit) {
    val cls = classes.first { it.id == classId }
    val context = LocalContext.current
    SimpleScaffold(title = t("Enrolled Students", "ಸೇರಿದ ವಿದ್ಯಾರ್ಥಿಗಳು"), onBack = onBack) {
        LazyColumn(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text(cls.title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        Text("${cls.dateLabel} • ${formatTime(cls.startTime)}", color = Muted)
                        Text(t("Total Enrolled: ${cls.enrolled}", "ಒಟ್ಟು ಸೇರಿದವರು: ${cls.enrolled}"), color = GuruOrange, fontWeight = FontWeight.Bold)
                    }
                }
            }
            items(seededStudents) { student ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Avatar(student.name.take(1), 48)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(student.name, fontWeight = FontWeight.Bold)
                            Text("${student.grade} • ${student.village}", color = Muted)
                        }
                        IconButton(onClick = { context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${student.phone}"))) }) {
                            Icon(Icons.Default.Call, null, tint = Success)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchBox(text: String, onClick: () -> Unit) {
    Card(onClick = onClick, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Search, null, tint = GuruOrange)
            Spacer(Modifier.width(12.dp))
            Text(text, color = Muted)
        }
    }
}

@Composable
private fun GuruCard(guru: Guru, language: Language, onClick: (Long) -> Unit) {
    Card(onClick = { onClick(guru.id) }, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Avatar(guru.initials, 58)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(if (language == Language.Kannada) guru.nameKn else guru.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(if (language == Language.Kannada) guru.villageKn else guru.village, color = Muted)
                Text(guru.skills.joinToString(" • ") { if (language == Language.Kannada) it.nameKn else it.name }, color = Muted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            RatingLine(guru.rating, guru.reviews, compact = true)
        }
    }
}

@Composable
private fun ClassCard(cls: MentorshipClass, language: Language, enrolled: Boolean, onClick: () -> Unit) {
    val remaining = cls.maxStudents - cls.enrolled
    Card(onClick = onClick, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Column(Modifier.weight(1f)) {
                    Text(if (language == Language.Kannada) cls.titleKn else cls.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(if (language == Language.Kannada) cls.locationKn else cls.location, color = Muted)
                }
                AssistChip(onClick = {}, label = { Text(if (enrolled) "Enrolled" else cls.status) })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                InfoLine(Icons.Default.CalendarMonth, "${cls.dateLabel} • ${formatTime(cls.startTime)}")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                AssistChip(onClick = {}, label = { Text(if (language == Language.Kannada) cls.skill.nameKn else cls.skill.name) })
                Spacer(Modifier.weight(1f))
                Text("$remaining/${cls.maxStudents} seats", color = if (remaining <= 3) DeepOrange else Success, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun SkillRow(language: Language, selectedSkill: Long? = null, onSkill: (Long) -> Unit) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(skills) { skill ->
            val selected = selectedSkill == skill.id
            FilterChip(selected = selected, onClick = { onSkill(skill.id) }, label = { Text(if (language == Language.Kannada) skill.nameKn else skill.name) })
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Ink)
}

@Composable
private fun InfoLine(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = GuruOrange, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text(text, color = Muted)
    }
}

@Composable
private fun Avatar(text: String, size: Int) {
    Box(
        Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(Brush.linearGradient(listOf(GuruOrange, StudentTeal))),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.White, fontSize = (size / 3).sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun LogoMark(size: Int) {
    Box(Modifier.size(size.dp).clip(CircleShape).background(Brush.linearGradient(listOf(GuruOrange, StudentTeal))), contentAlignment = Alignment.Center) {
        Icon(Icons.Default.School, null, tint = Color.White, modifier = Modifier.size((size * 0.52).dp))
    }
}

@Composable
private fun RatingLine(rating: Float, reviews: Int, compact: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Default.Star, null, tint = Color(0xFFFFB300), modifier = Modifier.size(if (compact) 16.dp else 20.dp))
        Spacer(Modifier.width(4.dp))
        Text("%.1f".format(rating), fontWeight = FontWeight.Bold)
        if (!compact) Text(" ($reviews)", color = Muted)
    }
}

@Composable
private fun AppreciationCard(name: String, message: String, rating: Float) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row { Text(name, fontWeight = FontWeight.Bold); Spacer(Modifier.weight(1f)); RatingLine(rating, 0, true) }
            Text(message, color = Muted)
        }
    }
}

@Composable
private fun GuruMini(guru: Guru, language: Language) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Avatar(guru.initials, 58)
        Spacer(Modifier.width(12.dp))
        Column {
            Text(if (language == Language.Kannada) guru.nameKn else guru.name, fontWeight = FontWeight.Bold)
            Text(if (language == Language.Kannada) guru.villageKn else guru.village, color = Muted)
        }
    }
}

@Composable
private fun StatsRow(t: (String, String) -> String, classes: Int, students: Int) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
        StatCard(Icons.Default.Dashboard, classes.toString(), t("Total Classes", "ಒಟ್ಟು ತರಗತಿಗಳು"), Modifier.weight(1f))
        StatCard(Icons.Default.Group, students.toString(), t("Total Students", "ಒಟ್ಟು ವಿದ್ಯಾರ್ಥಿಗಳು"), Modifier.weight(1f))
    }
}

@Composable
private fun StatCard(icon: ImageVector, value: String, label: String, modifier: Modifier) {
    Card(modifier) {
        Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, null, tint = GuruOrange, modifier = Modifier.size(34.dp))
            Text(value, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Muted)
        }
    }
}

@Composable
private fun EmptyState(text: String) {
    Column(Modifier.fillMaxWidth().padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Default.Search, null, tint = Muted, modifier = Modifier.size(64.dp))
        Spacer(Modifier.height(12.dp))
        Text(text, color = Muted)
    }
}

@Composable
private fun LogoutConfirmationDialog(
    t: (String, String) -> String,
    role: Role,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    val roleLabel = if (role == Role.Student) t("Student", "ವಿದ್ಯಾರ್ಥಿ") else t("Teacher", "ಶಿಕ್ಷಕ")
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(t("Logout", "ಲಾಗ್ ಔಟ್")) },
        text = { Text(t("You are logged in as $roleLabel. Do you want to logout?", "$roleLabel ಆಗಿ ಲಾಗಿನ್ ಆಗಿದ್ದೀರಿ. ಲಾಗ್ ಔಟ್ ಮಾಡಬೇಕೇ?")) },
        confirmButton = { TextButton(onClick = onConfirm) { Text(t("Yes", "ಹೌದು")) } },
        dismissButton = { TextButton(onClick = onDismiss) { Text(t("No", "ಇಲ್ಲ")) } }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    showLogout: Boolean = false,
    onLogout: () -> Unit = {},
    logoutText: String = "Logout",
    actions: @Composable () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null) }
            } else if (showLogout) {
                TextButton(onClick = onLogout) { Text(logoutText) }
            } else {
                Icon(Icons.Default.Menu, null, modifier = Modifier.padding(start = 16.dp))
            }
        },
        actions = { actions() }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SimpleScaffold(title: String, onBack: (() -> Unit)? = null, content: @Composable () -> Unit) {
    Scaffold(containerColor = AppBg, topBar = { TopBar(title, onBack) }) { padding ->
        Surface(Modifier.padding(padding).fillMaxSize(), color = AppBg) { content() }
    }
}

private fun formatTime(time: String): String {
    return try {
        val parser = SimpleDateFormat("HH:mm", Locale.US)
        val formatter = SimpleDateFormat("h:mm a", Locale.US)
        formatter.format(parser.parse(time) ?: Date())
    } catch (_: Exception) {
        time
    }
}
