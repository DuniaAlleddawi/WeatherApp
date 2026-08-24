# WeatherApp

##  Overview
A simple Java application to fetch and display weather data (via command-line or basic UI).  
This README explains the purpose, requirements, and how to build and run the project.

---

##  Requirements
- JDK 11 or newer  
- Maven or Gradle (if configured)  
- Internet connection  
- (Optional) Weather API key (e.g., OpenWeatherMap)

---

##  API Setup
Set your API key as an environment variable:

- macOS / Linux:
  export WEATHER_API_KEY="<your_api_key>"

- Windows (PowerShell):
  $env:WEATHER_API_KEY = "<your_api_key>"

---

##  Build
- Maven: `mvn clean package`  
- Gradle: `./gradlew build`  

The JAR file will be generated in `target/` (Maven) or `build/libs/` (Gradle).

---

## Run
- Maven: `java -jar target/WeatherApp.jar Cairo`  
- Gradle: `java -jar build/libs/WeatherApp.jar Cairo`  

---

##  Tests
- Maven: `mvn test`  
- Gradle: `./gradlew test`

---

##  Structure
- src/main/java → Source code  
- src/main/resources → Config files  
- src/test/java → Unit tests  

---

##  Contribution
Open issues for features/bugs, submit pull requests with clear descriptions.

---

##  License
Add your chosen license (MIT, Apache-2.0, etc.).
