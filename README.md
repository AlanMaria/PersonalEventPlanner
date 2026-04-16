# Personal Event Planner App

 Overview
This Android application allows users to manage personal events such as meetings, trips, and appointments. Users can create, view, update, and delete events using a structured interface.



 Features

- Add new events (Title, Category, Location, Date)
- View all events sorted by date
- Update existing events
- Delete events
- Input validation (empty fields & past date restriction)
- Local data storage using Room Database
- Smooth navigation using fragments and Bottom Navigation



 Technologies Used

- Kotlin
- Android Studio
- Room Persistence Library
- RecyclerView
- Jetpack Navigation Component
- Material UI Components



App Architecture

### 1. Room Database
- Entity: Event.kt
- DAO:EventDao.kt
- Database:EventDatabase.kt

Handles all CRUD operations and ensures data persistence.

### 2. ViewModel
- EventViewModel.kt  
Acts as a bridge between UI and database.

### 3. UI Components
- EventListFragment → Displays events using RecyclerView  
- AddEditEventFragment → Handles adding and editing events  

### 4. Navigation
- Single Activity (MainActivity)
- Navigation handled using Navigation Component and Bottom Navigation Bar



##  Validation Implemented

- Title cannot be empty  
- Date cannot be empty  
- Past dates are not allowed  
- User feedback via Toast messages  



##  How to Run

1. Clone the repository  
2. Open in Android Studio  
3. Sync Gradle  
4. Run on emulator or physical device  


##  Demo Video

https://youtu.be/IUTCbfi6_dI?si=dxDc_7EHJ0aNXuzr


## 👨‍💻 Author

Alan Maria George
