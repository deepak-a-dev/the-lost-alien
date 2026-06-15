# The Lost Alien — 2D Endless Runner

A 2D endless runner Android game built entirely from scratch in Java using Android Studio. The player controls an alien spaceship navigating through obstacles using the device's **physical tilt/orientation sensors** — no touch joystick, no buttons, just natural device movement.

---

## Gameplay

> *One day an alien got separated from his spaceship and is lost in space. Help him navigate through obstacles safely and find his way home.*

- Tilt your phone **left or right** to move the alien through gaps in the oncoming obstacle barriers
- The game **speeds up over time** — the longer you survive, the harder it gets
- Survive as long as possible and beat your high score

---

## Features

- **Sensor-based controls** — uses Android's Accelerometer and Magnetometer to detect real-world device orientation for movement
- **Custom game loop** — built with a dedicated game thread targeting a fixed 30 FPS using `SurfaceView`
- **Sprite animation system** — custom `Animation` and `AnimationManager` classes handling idle, walk-left and walk-right states
- **Accelerating difficulty** — obstacle speed increases over time using a square root curve for a gradual but relentless challenge
- **Scene management** — modular `Scene` / `SceneManager` architecture making it easy to add new screens
- **Story screen** — typewriter text animation introduces the game narrative before gameplay begins
- **Background music & audio** — looping background music on the main menu and a typewriter sound effect on the story screen
- **Score tracking** — real-time score displayed during gameplay with final score shown on game over

---

## Tech Stack

| Area | Technology |
|---|---|
| Language | Java |
| Platform | Android (Min SDK 26 / Target SDK 35) |
| Build System | Gradle 8.13 / AGP 8.13.2 |
| Rendering | Android `SurfaceView` + `Canvas` |
| Sensors | `SensorManager` — Accelerometer + Magnetometer |
| Architecture | Custom Scene/GameObject pattern |
| IDE | Android Studio |

---

## Architecture Overview

The project is built around a clean game architecture without any third-party game engine:

```
MainActivity          → Main menu screen
GameStory             → Story/intro screen with typewriter animation
NewActivity           → Hosts the game surface
  └── GamePanel       → SurfaceView that owns the game loop
       └── MainThread → Dedicated thread running update/draw at 30 FPS
            └── SceneManager → Routes updates and draw calls to active scene
                 └── GameplayScene → Core game logic
                      ├── RectPlayer + AnimationManager → Player with sprite animation
                      ├── ObstacleManager → Spawns, scrolls and recycles obstacles
                      └── OrientationData → Reads tilt sensors for player movement
```

---

## What I Learned Building This

- How to build a **real-time game loop** on Android using `SurfaceView` and a dedicated thread
- Working directly with **Android hardware sensors** (Accelerometer + Magnetometer) to compute device orientation
- Designing a **custom sprite animation system** from scratch
- Managing **game state** (active gameplay, game over, restart) without a framework
- Handling **Android activity lifecycle** correctly for sensors and game threads
- Modernizing a legacy Android project to target **Android 15 (SDK 35)** — updating deprecated fullscreen APIs, Gradle, and build tooling

---

## Project Status

Fully functional on modern Android devices (Android 8.0+). Originally built as a college project and subsequently modernized to run on the latest Android OS and toolchain.

---

## Author

**Deepak A**
- GitHub: [@deepak-a-dev](https://github.com/deepak-a-dev)
- Email: deepak.a.contact@gmail.com
