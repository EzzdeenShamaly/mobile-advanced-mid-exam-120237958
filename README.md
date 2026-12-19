# Mid Exam – Advanced Mobile Applications (Jetpack Compose)

Student: عزالدين مجدي شمالي · 120237958 · Model A

## Screens
| Screen | Content |
| --- | --- |
| Screen 1 – Welcome | Image, title and text from the design; **Go to Use** opens Screen 2, **Contact** opens Screen 3 |
| Screen 2 – Card screen | `TopAppBar`, `LazyColumn` of items, separate `CartListItem` composable, back button to Screen 1 |
| Screen 3 – Contact | `TopAppBar`, `Card`, `OutlinedTextField` fields, Send button, back button to Screen 1 |

Navigation uses `NavHost` and `NavController` (Navigation Compose). All code is in
`app/src/main/java/com/ezzdeen/exam/MainActivity.kt`; images are in `app/src/main/res/drawable`.

## Run
Open the folder in Android Studio and press Run. The debug APK is in `apk/app-debug.apk`.
