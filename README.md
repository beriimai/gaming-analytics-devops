# Gaming Analytics – Mahi's Branch

This branch adds automated gaming performance analysis using Java.

### Features
- **CSV Input:** Reads player match statistics from a CSV file.
- **Data Validation:** Skips invalid and duplicate records.
- **Player Ranking:** Ranks players using win rate (70%) and kill performance (30%).
- **Suspicious Activity Detection:** Flags players exceeding 15 kills per match for manual review.
- **Discord Notifications:** Sends leaderboard updates and suspicious activity alerts through a webhook.
- **JUnit Testing:** Includes 5 automated tests to check calculations, ranking and validation.

### Technologies
Java 17 | Maven | JUnit 5 | CSV | Discord Webhooks | GitHub

### Run
```bash
mvn clean test
mvn clean package
java -jar target/gaming-analytics-1.0.0.jar
```

Set `DISCORD_WEBHOOK_URL` as an environment variable to enable Discord notifications.
