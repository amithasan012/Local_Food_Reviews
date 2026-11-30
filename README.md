# Local Food Reviews - A Firebase-Based Restaurant Review and Discovery App

<p align="center">
 <img width="512" height="512" alt="cutlery" src="https://github.com/user-attachments/assets/13e43389-13cf-4df9-89eb-7cb8798d9324" />

</p>

<p align="center">
  <strong>Discover local restaurants, share food photos, and write honest reviews.</strong>
</p>

## Objective

The objective of **Local Food Reviews** is to provide a simple, secure mobile platform where people can discover local restaurants and share their own food experiences. Users can create an account, add one food photo with a restaurant review, search reviews by restaurant or cuisine, and manage only the reviews that they created.

## Introduction

Local Food Reviews is a Kotlin Android application developed in Android Studio with Firebase Authentication and Cloud Firestore. The application focuses on a clear student-project workflow rather than complex commercial features: a user signs in, browses food reviews, searches the feed, posts a review, and can later edit or delete their own review.

The UI uses a distinct **forest-green, saffron, and warm-ivory** design. Input text and labels are black for visibility, primary action buttons use white labels on green, and the selected navigation drawer item uses a dark-green rounded background with white text. The project uses **Cloud Firestore**, not Firebase Realtime Database, and avoids paid APIs. Because Firebase Cloud Storage requires a billing-enabled project under current Firebase policy, the app compresses a selected photo and stores a small data URI in the Firestore review document. This is suitable for a small demonstration project, not a high-volume production image service.

## Features

### Account Management

- Register using a unique username, email address, password, and password confirmation.
- Case-insensitive unique username validation using the `usernames/{lowercaseUsername}` collection.
- Email-and-password sign-in through Firebase Authentication.
- Remembered sign-in session: reopening the app returns the signed-in user to the Feed.
- Change password after confirming the current password.
- Sign out securely from the navigation drawer.

### Restaurant Review Management

- Add exactly one food photo for each review.
- Enter a restaurant name, cuisine, and a 10–1024 character review.
- Display a photo preview before posting.
- Compress/resize the selected image before saving so it stays inside a Firestore-safe document size.
- View only the current user’s posts on **Your Reviews**.
- Edit restaurant name, cuisine, review text, or photo from an inline editor.
- Delete a review after a confirmation dialog.

### Restaurant Discovery

- Browse a live RecyclerView feed of restaurant review cards.
- Each review card includes a circular author initial, username/date, image, restaurant name, cuisine, and review text.
- Search while typing by **restaurant name** or **cuisine**.
- Search is case-insensitive: `Thai`, `thai`, and `THAI` return the same matching results.
- Pull down to refresh the feed.

### Navigation and Security

- Navigation drawer: Explore Reviews, Create Review, Your Reviews, Reset Password, and Logout.
- Drawer header displays the current user’s circular initial, username, and email.
- The selected navigation item switches to white text/icon on a dark-green rounded background.
- Firestore rules require authentication and enforce review ownership.
- A user can only update or delete a review where the stored `uid` matches their Firebase Auth UID.
- Clear validation, loading states, and network error messages are included.

## Workflow

### New User

1. Open the app and select **Create an account**.
2. Enter a unique username, valid email address, password, and matching confirmation password.
3. The app creates the Firebase account and reserves the lowercase username in Firestore.
4. The user is taken to the Food Reviews feed.

### Signed-In User

1. Browse recent restaurant reviews on the Feed.
2. Use the search box to find a restaurant or cuisine.
3. Open the drawer and select **Create review**.
4. Select one local JPG/PNG image, enter restaurant/cuisine details, and write a review.
5. Publish the review; it appears in the Feed.
6. Open **Your Reviews** to edit the review or delete it after confirmation.
7. Use **Change password** or **Logout** from the drawer when needed.

## Methodology

The application follows a standard Android architecture suitable for a small Kotlin/Firebase project:

- **Kotlin + XML:** Kotlin manages behaviour; XML provides the mobile layouts.
- **Single Activity + Fragments:** `MainActivity` hosts navigation and the drawer. Individual Fragments provide Login, Register, Feed, Create Review, Your Reviews, and Change Password screens.
- **Repository pattern:** `FirebaseRepository` keeps Firebase calls separate from UI code.
- **Firebase Authentication:** Handles email/password account creation, sign-in, session persistence, reauthentication, and password updates.
- **Cloud Firestore:** Stores users, username reservations, and review documents. Snapshot listeners provide live Feed/Your Reviews updates.
- **ImageCodec:** Uses Android’s Open Document picker, retains image read access, reduces image size, JPEG-compresses it, and converts it to a small data URI before posting.
- **Firestore Security Rules:** Protect users, username reservations, and review ownership on the server side.

## Application Benefits

- Gives food lovers a focused place to share local restaurant experiences.
- Makes food reviews easy to understand by combining author, restaurant, cuisine, image, date, and review text in one card.
- Supports direct, instant restaurant/cuisine discovery through live search.
- Gives authors control over their own content without allowing them to modify another user’s review.
- Uses Firebase services that are appropriate for a small classroom/demo application without requiring paid APIs.

## Screenshots

> **Note:** The images below are UI screenshots/mock-ups for the implemented Local Food Reviews layouts. Replace the image URLs with your own uploaded GitHub screenshots if you later capture new emulator images.

### Account Management

| Login |
|---|
| <img width="300" height="500" alt="Login screen" src="https://github.com/user-attachments/assets/4edc931d-dabd-455e-adfd-6cd782b61489" /> |
| Create Account |
|---|
| <img width="300" height="500" alt="Create account screen" src="https://github.com/user-attachments/assets/0de62577-c098-4022-9ca5-db408329ccd4" /> |
| Change Password |
|---|
| <img width="300" height="500" alt="Change password screen" src="https://github.com/user-attachments/assets/9c84539c-49cb-416a-bd8c-f6dc5a80ce5b" /> |

### Restaurant Exploration and Navigation

| Review Feed and Search |
|---|
| <img width="300" height="500" alt="Review feed screen" src="https://github.com/user-attachments/assets/92d3ae06-3ec6-41e2-a014-43d81ff144d4" /> |
| Navigation Drawer |
|---|
| <img width="300" height="500" alt="Navigation drawer screen" src="https://github.com/user-attachments/assets/26975036-2f70-4c9c-b720-9d18f20ee4c4" /> |

### Review Creation and Management

| Create Review |
|---|
| <img width="300" height="500" alt="Create review screen" src="https://github.com/user-attachments/assets/f2134b57-3b3f-4e3f-97d6-76bfb1827e83" /> |
| Your Reviews / Inline Edit |
|---|
| <img width="300" height="500" alt="Your reviews screen" src="https://github.com/user-attachments/assets/b027f6b6-87b9-4ebc-a56d-5f65ec339968" /> |

## Firebase Data Design

```text
users/{uid}
  uid, username, usernameLowercase, email, createdAt

usernames/{lowercaseUsername}
  uid, username

reviews/{reviewId}
  uid, username
  restaurantName, restaurantNameLowercase
  cuisine, cuisineLowercase
  caption, photoBase64
  createdAt, updatedAt
```

## Getting Started

1. Download or clone this repository.
2. Open the outer **`LocalFoodReviews`** folder in Android Studio — do not open only the `app` folder.
3. Wait for Gradle sync to finish.
4. Create a Firebase project and register an Android app with this package name:

   ```text
   com.localfoodreviews.app
   ```

5. Download Firebase’s `google-services.json` file and place it here:

   ```text
   LocalFoodReviews/app/google-services.json
   ```

6. Enable **Email/Password** under Firebase Console → Authentication → Sign-in method.
7. Create a **Cloud Firestore** database in Production mode.
8. In Firebase Console → Firestore Database → Rules, publish the contents of:

   ```text
   firebase/firestore.rules
   ```

9. Select an emulator or Android device and click **Run ▶** in Android Studio.

> Do not paste `firebase/firestore.rules` into **Realtime Database → Rules**. This project uses Cloud Firestore, and the two rule formats are different.

## Requirements

- Android Studio with JDK 17 support
- Android SDK / emulator or a physical Android device running API 24 (Android 7.0) or newer
- Internet connection for Firebase services and Gradle dependency download
- Firebase project with Authentication and Cloud Firestore enabled
- `google-services.json` placed in `app/` (not included in the repository because it belongs to your Firebase project)

## Project Structure

```text
LocalFoodReviews/
├── app/
│   ├── src/main/java/com/localfoodreviews/app/
│   │   ├── data/       # Firebase repository and model classes
│   │   ├── ui/         # Activity, fragments, RecyclerView adapter
│   │   └── util/       # Image compression and view helpers
│   └── src/main/res/   # XML layouts, theme, navigation, menu, drawables
├── docs/images/        # Local documentation images and UI mock-ups
├── firebase/
│   ├── firestore.rules
│   └── storage.rules   # disabled reference; Cloud Storage is not used
├── README.md
└── build.gradle.kts
```

## Testing Checklist

- [ ] Invalid email, missing password, mismatched password, and duplicate username show clear feedback.
- [ ] A remembered signed-in user opens directly on the Feed after restarting the app.
- [ ] A review cannot be posted without one photo, a restaurant, cuisine, and valid review text.
- [ ] Search matches restaurant and cuisine values without case sensitivity.
- [ ] A user can edit/delete only their own reviews.
- [ ] Incorrect current password is rejected during password change.
- [ ] Logging out returns to Login and does not reopen authenticated pages with Back.

## Contributions

This is a student project. Improvements and suggestions are welcome. Before adding a feature, keep the project’s free-plan requirement and Firebase security rules in mind. If you change the Firestore document structure, update `firebase/firestore.rules` at the same time.

## Contact

```text
amithasanmr@gmail.com
```

## Author

**M.R. Amit Hasan**  
**2320405**  
*Department of CSE*  
*University of Brahmanbaria*  
**Year:** 2026
