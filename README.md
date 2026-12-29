<img src="assets/banner.svg" width="100%" alt="Java web testing: Selenium opens a page and ticks its checkboxes, JUnit checks the result, and all three tests pass">

<p align="center">
  <br>
  <img src="https://img.shields.io/badge/Java-17-0a0d1f?style=flat-square&logo=openjdk&logoColor=white&labelColor=0a0d1f&color=fb923c" alt="Java 17">
  <img src="https://img.shields.io/badge/Selenium-4.20-0a0d1f?style=flat-square&logo=selenium&logoColor=43b02a&labelColor=0a0d1f&color=43b02a" alt="Selenium 4.20">
  <img src="https://img.shields.io/badge/JUnit-5.10-0a0d1f?style=flat-square&logo=junit5&logoColor=25a162&labelColor=0a0d1f&color=6366f1" alt="JUnit 5.10">
  <img src="https://img.shields.io/badge/Maven-build-0a0d1f?style=flat-square&logo=apachemaven&logoColor=c71a36&labelColor=0a0d1f&color=22d3ee" alt="Maven">
</p>

<p align="center">
  <a href="#the-tests"><b>The tests</b></a>
  &nbsp;&middot;&nbsp;
  <a href="#running-them">Running them</a>
  &nbsp;&middot;&nbsp;
  <a href="#how-its-built">How it's built</a>
</p>

<br>

Automated web tests in Java. Selenium drives a real Chrome browser through the pages a person would use, and JUnit 5 checks that what happened is what should have. The target is [the-internet](https://the-internet.herokuapp.com), a public site made for practising test automation.

<br>

## The tests

| Test | Page | What it does | It passes when |
|---|---|---|---|
| **[`SiteAvailabilityTest`](src/test/java/SiteAvailabilityTest.java)** | `/checkboxes` | Sends a plain HTTP `GET` with Java's built-in `HttpClient`, no browser | The server answers `200`, or redirects with `301` or `302` |
| **[`CheckboxTest`](src/test/java/CheckboxTest.java)** | `/checkboxes` | Opens the page in Chrome, finds the checkboxes and ticks each one that isn't ticked yet | There are exactly two checkboxes, and both are ticked |
| **[`InputsTest`](src/test/java/InputsTest.java)** | `/inputs` | Focuses the number field and presses the up arrow twice | The field's value is `2` |

The availability test runs in under a second, and the two browser tests take a few seconds each, mostly to start Chrome.

<br>

## Running them

You need **JDK 17** or newer, **Maven**, **Google Chrome** and an internet connection. There's no driver to download: Selenium Manager, built into Selenium, finds a ChromeDriver that matches your Chrome by itself.

```bash
git clone https://github.com/kotsarakos/JavaWebTesting.git
cd JavaWebTesting

mvn test                      # all tests, with a visible browser
mvn test -Dheadless=true      # the same, with the browser hidden
mvn test -Dtest=CheckboxTest  # a single test class
```

Maven prints a summary at the end, such as `Tests run: 3, Failures: 0, Errors: 0, Skipped: 0`, and writes a report for each class to `target/surefire-reports/`.

> [!TIP]
> Use `-Dheadless=true` on a server or in CI, where there's no screen for the browser window.

<br>

## How it's built

```mermaid
flowchart LR
    B["BrowserTest<br/>opens Chrome before each test,<br/>closes it after, even on failure"]
    B --> C["CheckboxTest"]
    B --> I["InputsTest"]
    S["SiteAvailabilityTest<br/>plain HTTP, no browser"]
```

- **One place for the browser.** [`BrowserTest`](src/test/java/BrowserTest.java) starts Chrome in `@BeforeEach` and quits it in `@AfterEach`. A test that fails halfway still closes its browser, and the browser tests themselves contain only the steps and the checks.
- **Waits, not pauses.** `InputsTest` waits until the value has changed, for at most five seconds, so it is as quick as the page allows and doesn't fail on a slow day.
- **The address lives in one constant.** `BrowserTest.BASE_URL` holds the site's address, so pointing the browser tests at another copy of the site is a one-line change.

<details>
<summary><b>Project layout</b></summary>
<br>

```
pom.xml                         Maven build: Java 17, JUnit 5, Selenium 4
src/test/java/
  BrowserTest.java              starts and stops Chrome around each browser test
  SiteAvailabilityTest.java     is the site up?
  CheckboxTest.java             ticks both checkboxes
  InputsTest.java               raises a number field with the arrow keys
assets/                         the banner of this README
```

</details>

<br>

<p align="center">
  <sub>Made by <a href="https://github.com/kotsarakos"><b>Konstantinos Kotsaras</b></a> · <a href="https://kotsaras.dev">kotsaras.dev</a></sub>
</p>
