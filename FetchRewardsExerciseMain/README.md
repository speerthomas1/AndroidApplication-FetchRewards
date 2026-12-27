# FetchRewardsExercise
Fetch Rewards Coding Exercise - Software Engineering - Mobile Application

Dev Notes:
A native Android app written in Kotlin that retrieves the data from https://fetch-hiring.s3.amazonaws.com/hiring.json.

Displays list of items from the data to the user based on the following requirements:
1. Display all the items grouped by "listId"
2. Sort the results first by "listId" then by "name" when displaying.
3. Filter out any items where "name" is blank or null.
4. The final result should be displayed to the user in an easy-to-read list

The Application has been developed with the Kotlin programming language using Model-View-ViewModel architecture as well as the following libraries: Jetpack Compose, Material 3, Navigation 3, ViewModel, LiveData, and Retrofit.

The project is buildable on the latest (non-pre release) tools and supporting the current release mobile Operating System.

Tooling (last updated December 2026):
- Android Gradle Plugin 9.5.3 with Gradle 9.6.1 and Kotlin 2.4.21
- Compiles against Android 17 QPR1 (API level 37.1) and targets Android 17 (API level 37); minimum supported version is Android 8.0 (API level 26)
- Requires JDK 17 or newer to build

