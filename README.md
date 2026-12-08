# Dairy Farming & Kisan App — Android prototype v1.1

Hindi-first Android starter project built with Kotlin + Jetpack Compose.

## Included in this package
- Home dashboard and Hindi navigation
- Milk-entry and animal-record demo screens
- Cow/buffalo listing form with breed, age, daily milk yield, price, location and phone
- Call/WhatsApp launch actions for locally-created demo listings
- Local in-app chat demonstration screen
- Mandi prices, schemes and profile information placeholder screens
- Firebase Firestore security-rules template and owner-admin Cloud Function template

## Open in Android Studio
1. Install Android Studio and Android SDK 35.
2. Open the `DairyFarmingKisanApp` folder.
3. Allow Gradle sync, then run on an emulator or Android phone.

This archive is a source-code project, **not an installable APK**. This environment does not have the Android SDK/Gradle build environment configured to compile and sign an APK.

## Important: demo vs production
The current app UI does not yet connect to Firebase. Milk/animal records, listings and chat are local in-memory demonstrations and are not shared with other users or guaranteed to persist after closing the app. The call/WhatsApp actions open the phone's dialer or WhatsApp link only for the sample listing data.

Not yet implemented: real OTP/Google authentication, cloud sync, image upload, live buyer/seller chat, real public marketplace, listing approval dashboard, live mandi rates, verified scheme feed, AdMob, payments, Premium entitlements, and production moderation.

## Firebase backend template
See `firebase/README.md` and `firestore.rules`. The Firestore rules require authenticated ownership and an `admin` custom claim for owner-only moderation. The Cloud Function contains an owner UID placeholder. Replace it only in your own Firebase project and deploy after testing with Firebase Emulator Suite. **The Android client currently does not call this backend.**

For real authentication, create a Firebase project, register package `in.dairykisan.app`, enable Phone and Google providers, and place your generated `google-services.json` in `app/`. Never share service-account private keys or passwords in chat.

## Before public release
Add and test Firebase Auth, Firestore and Storage rules, App Check, seller verification, listing review, report/block controls, rate limits, account deletion, privacy policy, terms, support contact, consent and Google Play Data Safety disclosures. Use official government sources for mandi/scheme information and show source plus last-updated time. Get a security review before storing real farmer data.


## Firebase configuration (December 2026)

The Firebase Android configuration file supplied for project `dairy-farming-kisan` has been placed at `app/google-services.json`. The Google Services Gradle plugin and Firebase BoM/Auth/Firestore/Storage dependencies are declared. This prepares the project to initialize Firebase when opened and built with Android Studio. Authentication, Firestore reads/writes, Storage uploads, chat, and marketplace flows are not yet implemented or verified.

Do not publish `google-services.json` as a secret; it contains client configuration. Keep privileged service-account keys and private credentials out of the app and source repository.
