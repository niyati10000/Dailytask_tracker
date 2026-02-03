# Daily Task Tracker 📝

A simple and efficient Android application designed to help users maintain consistency with their daily routines. Built using **Java** and **Android Studio**, this app allows users to check off daily tasks, visualize their progress through color cues, and get a summary of their productivity.

## 📱 Features

* **Interactive Checklist:** 11 customizable daily tasks to track.
* **Visual Feedback:**
    * **Checked:** Background turns **White** (indicating completion).
    * **Unchecked:** Background turns **Blue** (indicating pending/incomplete).
* **Progress Counter:** Calculates and displays the total number of completed tasks via a Toast message.
* **Reset Functionality:** A "Clear" button to uncheck all tasks and start the day fresh.
* **Edge-to-Edge Design:** Implements modern Android UI standards.

## 🛠️ Tech Stack

* **Language:** Java
* **IDE:** Android Studio Ladybug (or newer)
* **UI:** XML (ConstraintLayout/LinearLayout)
* **SDK:** Android SDK (Min SDK: 24, Target SDK: 34)

## ⚙️ How to Customize Tasks

This application is designed to be flexible. You can easily change the task names (e.g., changing "Task 1" to "Drink Water" or "Read a Book") without touching the Java logic.

**To modify the tasks:**

1.  Open the project in **Android Studio**.
2.  Navigate to `app > src > main > res > layout > activity_main.xml`.
3.  Click on any **CheckBox**.
4.  In the **Attributes** panel, change the `text` property to whatever task you want.

**Alternatively (Recommended Method):**
If your text is stored in `strings.xml`:
1.  Navigate to `app > src > main > res > values > strings.xml`.
2.  Modify the string values:
    ```xml
    <string name="task_1">Drink 2L Water</string>
    <string name="task_2">Read 10 Pages</string>
    <string name="task_3">Workout</string>
    ```

## 🚀 Getting Started

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/your-username/daily-task-tracker.git](https://github.com/your-username/daily-task-tracker.git)
    ```
2.  Open **Android Studio**.
3.  Select **File > Open** and locate the cloned folder.
4.  Let Gradle sync the project dependencies.
5.  Connect your Android device or start an Emulator.
6.  Click the **Run** (Play) button.

## 📸 Screenshots
<img width="795" height="644" alt="image" src="https://github.com/user-attachments/assets/c1bd3d08-d883-4b4d-b4ab-f27cff2072ea" />


## 🤝 Contributing

Contributions are welcome! If you have ideas for new features (like saving data locally using SharedPreferences or a Database), feel free to fork the repository and submit a pull request.

1.  Fork the Project
2.  Create your Feature Branch (`git checkout -b feature/NewFeature`)
3.  Commit your Changes (`git commit -m 'Add some NewFeature'`)
4.  Push to the Branch (`git push origin feature/NewFeature`)
5.  Open a Pull Request

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
