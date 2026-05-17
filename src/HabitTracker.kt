import java.time.LocalDate
import java.util.Scanner
import java.util.InputMismatchException

class HabitTracker{
    private val habits = mutableListOf<Habit>()
    private val scanner = Scanner(System.`in`)
    fun start(){
        var exit = false
        while (!exit){
            println("\n--- HabitTracker ---")
            println("1. Add Hahit")
            println("2. Mark Habit Completed")
            println("3. View Habit")
            print("Enter ur choice: ")
            try{
                when (scanner.nextInt()){
                    1 -> addHabit()
                    2 -> markHabitCompleted()
                    3 -> viewHabit()
                    4 ->{
                        exit = true
                        println("Exiting HabitTracker.")
                    }
                    else -> println("Invalid option.")
                }
            } catch (e: InputMismatchException){
                println("Invalid Input.Please Enter a valid number;")
                scanner.next()
            }
        }
    }
    private fun addHabit(){
        print("Enter habit name:")
        val name = scanner.next()
        habits.add(Habit(name))
        println("Habit '$name' add successfully.")
    }
    private fun markHabitCompleted(){
        if(habits.isEmpty()){
            println("No habit remark")
            return
        }
        println("Select habit to remark completed")
        habits.forEachIndexed{index,habit ->
            println("${index+1}.${habit.name}")
        }
        val choice = scanner.nextInt()
        if(choice in 1..habits.size){
            val selectedHabit = habits[choice-1]
            selectedHabit.completedDates.add(LocalDate.now())
            println("Marked '${selectedHabit.name}' as completed for today.")
        }else{
            println("Invalid Choice.")
        }
    }
    private fun viewHabit(){
        if(habits.isEmpty()){
            println("No habit track yet")
        }else{
            habits.forEach{habit ->
                println("${habit.name} - Completed on: ${habit.completedDates}")
            }
        }
    }
}