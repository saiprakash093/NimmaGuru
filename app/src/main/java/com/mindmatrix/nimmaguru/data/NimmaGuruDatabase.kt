package com.mindmatrix.nimmaguru.data

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "gurus")
data class GuruEntity(
    @PrimaryKey(autoGenerate = true) val guruId: Long = 0,
    val name: String,
    val nameKannada: String,
    val age: Int,
    val phoneNumber: String,
    val village: String,
    val villageKannada: String,
    val address: String,
    val addressKannada: String,
    val profileImagePath: String? = null,
    val bio: String,
    val bioKannada: String,
    val experience: String,
    val experienceKannada: String,
    val isActive: Boolean = true,
    val rating: Float = 0f,
    val totalReviews: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "skills")
data class SkillEntity(
    @PrimaryKey(autoGenerate = true) val skillId: Long = 0,
    val skillName: String,
    val skillNameKannada: String,
    val category: String,
    val categoryKannada: String,
    val icon: String? = null
)

@Entity(
    tableName = "guru_skills",
    primaryKeys = ["guruId", "skillId"],
    foreignKeys = [
        ForeignKey(entity = GuruEntity::class, parentColumns = ["guruId"], childColumns = ["guruId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = SkillEntity::class, parentColumns = ["skillId"], childColumns = ["skillId"], onDelete = ForeignKey.CASCADE)
    ]
)
data class GuruSkillEntity(
    val guruId: Long,
    val skillId: Long,
    val proficiencyLevel: String = "Expert"
)

@Entity(
    tableName = "available_slots",
    foreignKeys = [ForeignKey(entity = GuruEntity::class, parentColumns = ["guruId"], childColumns = ["guruId"], onDelete = ForeignKey.CASCADE)]
)
data class AvailableSlotEntity(
    @PrimaryKey(autoGenerate = true) val slotId: Long = 0,
    val guruId: Long,
    val dayOfWeek: String,
    val startTime: String,
    val endTime: String,
    val location: String,
    val locationKannada: String,
    val maxStudents: Int = 10,
    val currentEnrolled: Int = 0
)

@Entity(
    tableName = "classes",
    foreignKeys = [
        ForeignKey(entity = GuruEntity::class, parentColumns = ["guruId"], childColumns = ["guruId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = SkillEntity::class, parentColumns = ["skillId"], childColumns = ["skillId"], onDelete = ForeignKey.CASCADE)
    ]
)
data class ClassEntity(
    @PrimaryKey(autoGenerate = true) val classId: Long = 0,
    val guruId: Long,
    val skillId: Long,
    val title: String,
    val titleKannada: String,
    val description: String,
    val descriptionKannada: String,
    val classDate: Long,
    val startTime: String,
    val endTime: String,
    val location: String,
    val locationKannada: String,
    val maxStudents: Int,
    val enrolledCount: Int = 0,
    val status: String = "Scheduled"
)

@Entity(tableName = "students")
data class StudentEntity(
    @PrimaryKey(autoGenerate = true) val studentId: Long = 0,
    val name: String,
    val nameKannada: String,
    val phoneNumber: String,
    val village: String,
    val villageKannada: String,
    val grade: String,
    val parentName: String,
    val parentNameKannada: String,
    val parentPhone: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "enrollments",
    foreignKeys = [
        ForeignKey(entity = StudentEntity::class, parentColumns = ["studentId"], childColumns = ["studentId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = ClassEntity::class, parentColumns = ["classId"], childColumns = ["classId"], onDelete = ForeignKey.CASCADE)
    ]
)
data class EnrollmentEntity(
    @PrimaryKey(autoGenerate = true) val enrollmentId: Long = 0,
    val studentId: Long,
    val classId: Long,
    val enrolledAt: Long = System.currentTimeMillis(),
    val status: String = "Enrolled"
)

@Entity(
    tableName = "appreciations",
    foreignKeys = [
        ForeignKey(entity = StudentEntity::class, parentColumns = ["studentId"], childColumns = ["studentId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = GuruEntity::class, parentColumns = ["guruId"], childColumns = ["guruId"], onDelete = ForeignKey.CASCADE)
    ]
)
data class AppreciationEntity(
    @PrimaryKey(autoGenerate = true) val appreciationId: Long = 0,
    val studentId: Long,
    val guruId: Long,
    val message: String,
    val messageKannada: String,
    val rating: Float,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "villages")
data class VillageEntity(
    @PrimaryKey(autoGenerate = true) val villageId: Long = 0,
    val villageName: String,
    val villageNameKannada: String,
    val district: String,
    val districtKannada: String,
    val taluk: String,
    val talukKannada: String
)

@Dao
interface GuruDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertGuru(guru: GuruEntity): Long
    @Update suspend fun updateGuru(guru: GuruEntity)
    @Delete suspend fun deleteGuru(guru: GuruEntity)
    @Query("SELECT * FROM gurus WHERE guruId = :id") fun getGuruById(id: Long): Flow<GuruEntity?>
    @Query("SELECT * FROM gurus WHERE isActive = 1 ORDER BY rating DESC, name ASC") fun getAllActiveGurus(): Flow<List<GuruEntity>>
    @Query("SELECT * FROM gurus WHERE village LIKE '%' || :village || '%' AND isActive = 1") fun getGurusByVillage(village: String): Flow<List<GuruEntity>>
    @Transaction
    @Query("SELECT DISTINCT g.* FROM gurus g INNER JOIN guru_skills gs ON g.guruId = gs.guruId INNER JOIN skills s ON gs.skillId = s.skillId WHERE s.skillName LIKE '%' || :skill || '%' AND g.isActive = 1")
    fun searchGurusBySkill(skill: String): Flow<List<GuruEntity>>
    @Query("UPDATE gurus SET rating = :newRating, totalReviews = :totalReviews WHERE guruId = :guruId")
    suspend fun updateGuruRating(guruId: Long, newRating: Float, totalReviews: Int)
}

@Dao
interface SkillDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSkill(skill: SkillEntity): Long
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertGuruSkill(guruSkill: GuruSkillEntity)
    @Query("SELECT * FROM skills ORDER BY category, skillName") fun getAllSkills(): Flow<List<SkillEntity>>
}

@Dao
interface ClassDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertClass(classEntity: ClassEntity): Long
    @Update suspend fun updateClass(classEntity: ClassEntity)
    @Query("SELECT * FROM classes WHERE classDate >= :startDate ORDER BY classDate ASC") fun getUpcomingClasses(startDate: Long = System.currentTimeMillis()): Flow<List<ClassEntity>>
    @Query("SELECT * FROM classes WHERE guruId = :guruId AND classDate >= :today ORDER BY classDate ASC") fun getClassesByGuru(guruId: Long, today: Long = System.currentTimeMillis()): Flow<List<ClassEntity>>
    @Query("SELECT * FROM classes WHERE location LIKE '%' || :location || '%' AND classDate >= :today ORDER BY classDate ASC") fun getClassesByLocation(location: String, today: Long = System.currentTimeMillis()): Flow<List<ClassEntity>>
}

@Dao
interface StudentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertStudent(student: StudentEntity): Long
    @Query("SELECT * FROM students ORDER BY name") fun getStudents(): Flow<List<StudentEntity>>
}

@Dao
interface EnrollmentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun enroll(enrollment: EnrollmentEntity): Long
    @Query("DELETE FROM enrollments WHERE studentId = :studentId AND classId = :classId") suspend fun unenroll(studentId: Long, classId: Long)
    @Query("SELECT * FROM enrollments WHERE classId = :classId") fun getEnrollmentsByClass(classId: Long): Flow<List<EnrollmentEntity>>
}

@Dao
interface AppreciationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAppreciation(appreciation: AppreciationEntity): Long
    @Query("SELECT * FROM appreciations WHERE guruId = :guruId ORDER BY createdAt DESC") fun getAppreciationsByGuru(guruId: Long): Flow<List<AppreciationEntity>>
}

@Dao
interface VillageDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertVillage(village: VillageEntity): Long
    @Query("SELECT * FROM villages ORDER BY villageName") fun getVillages(): Flow<List<VillageEntity>>
}

@Database(
    entities = [
        GuruEntity::class,
        SkillEntity::class,
        GuruSkillEntity::class,
        AvailableSlotEntity::class,
        ClassEntity::class,
        StudentEntity::class,
        EnrollmentEntity::class,
        AppreciationEntity::class,
        VillageEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class NimmaGuruDatabase : RoomDatabase() {
    abstract fun guruDao(): GuruDao
    abstract fun skillDao(): SkillDao
    abstract fun classDao(): ClassDao
    abstract fun studentDao(): StudentDao
    abstract fun enrollmentDao(): EnrollmentDao
    abstract fun appreciationDao(): AppreciationDao
    abstract fun villageDao(): VillageDao
}
