import java.time.LocalDate

data class Habit(
    val name: String,
    val startDate: LocalDate = LocalDate.now(),
    val completedDates: MutableList<LocalDate> = mutableListOf()
)