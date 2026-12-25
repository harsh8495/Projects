# Selenium Test Automation Projects

UI automation practice projects built with Java, Selenium WebDriver,
TestNG and Gradle.

## Projects

### Flipkart Search (`XFLIPKART_SEARCH`)
- Sorts washing machines by popularity and counts those rated 4.0 or lower
- Lists iPhones with a discount above 8%
- Finds the top 5 most-reviewed coffee mugs rated 4 stars and above

### Google Form (`XGOOGLE_FORM`)
- Fills and submits a form with text, option, dropdown, date and time fields
- Waits for the confirmation message and prints it

### YouTube Search (`XYOUTUBE_SEARCH`)
- Opens the About page and prints its text
- Checks certification and category in top-selling movies
- Checks the song count of a music playlist
- Prints live news titles and totals their viewer counts

## Tech Stack
Java, Selenium 4, TestNG, Gradle

## Framework Highlights
- Reusable wrapper methods for common actions
- Explicit waits for dynamic elements
- SoftAssert validations (YouTube project)

## How to Run
Prerequisites: JDK (add your version) and Google Chrome

    cd XYOUTUBE_SEARCH
    ./gradlew test        # Windows: gradlew.bat test

Use the same steps for the other project folders.
