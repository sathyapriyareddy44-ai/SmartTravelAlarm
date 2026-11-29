# Smart Travel Alarm

An Android application starter project built with **Java** and **XML**.

## Planned features
- Journey details: start point, destination and transport mode
- Luggage manager: add named bags and mark each as collected
- Destination alarm screen with bag count and checklist
- GPS-based destination proximity alarm (next development phase)
- Travel reminders and optional expense tracking

## Current starter implementation
- Home screen with navigation to Journey, Luggage and Alarm
- Journey details saved locally using SharedPreferences
- Luggage names saved locally; users can add and check off bags
- Demo alarm screen showing the saved destination and luggage checklist

## Open in Android Studio
1. Extract this ZIP.
2. Open Android Studio → **Open**.
3. Select the extracted `SmartTravelAlarm` folder.
4. Allow Gradle sync to finish.
5. Run the `app` configuration on an emulator or Android phone.

## Important
The alarm screen in this starter is a demonstration screen. Automatic GPS destination detection, background location handling, alarm scheduling and production notification permissions still need to be implemented and tested. Google Maps API keys are not included; never commit private API keys to GitHub.

## Suggested next steps
1. Add Google Maps/Places destination selection.
2. Request foreground and background location permissions appropriately.
3. Monitor distance to the destination using a location service.
4. Trigger a notification/alarm when the user enters the selected radius.
5. Add trip history and expense tracking.
