package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;
import java.util.logging.Level;
import java.util.List;


import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        @Test
        public void testCase01() {
                SoftAssert softAssert = new SoftAssert();

                WebElement menu_button = driver.findElement(By.xpath("//button[contains(@aria-label,'Guide')]"));
                menu_button.click();

                String URL = driver.getCurrentUrl();
                softAssert.assertEquals(URL, "https://www.youtube.com/", "URL is not correct");

                WebElement About = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
                About.click();

                WebElement AboutText = driver.findElement(By.xpath("//p[contains(@class,'lb-font-display-3')]"));
                String Text = AboutText.getText();
                System.out.println("About Text: " + Text);

                softAssert.assertAll();
        }


        @Test
        public void testCase02() throws InterruptedException {
                SoftAssert softAssert = new SoftAssert();

                WebElement menu_button = driver.findElement(By.xpath("//button[contains(@aria-label,'Guide')]"));
                menu_button.click();

                Thread.sleep(2000);
                WebElement movies = driver.findElement(By.xpath("//a[contains(@title,'Movies')]"));
                movies.click();
                
                Thread.sleep(2000);
                WebElement right_arrow = driver.findElement(By.xpath("//button[contains(@aria-label,'Next')]"));

                // xpath for right arrow if it has more than one page of movies: //span[contains(text(),'Top selling')]/ancestor::div[@id='dismissible']//button[@aria-label='Next']

                while (right_arrow.isDisplayed()) {
                        right_arrow.click();
                        if(right_arrow.isDisplayed() == false){
                                break;
                        }
                }
                Thread.sleep(2000);

                WebElement movie_rating = driver.findElement(By.xpath("(//badge-shape[contains(@aria-label,'U') or contains(@aria-label,'A')])[position()=last()]"));

                String rating = movie_rating.getText();
                System.out.println("Movie Rating: " + rating);

                softAssert.assertTrue(rating.equals("A") || rating.equals("U") || rating.equals("U/A") || rating.equals("U/A16+"), "Rating is not A or U or U/A or U/A16+");

                Thread.sleep(2000);

                WebElement movie_genre = driver.findElement(By.xpath("(//a[contains(@class,'ytd-grid-movie-renderer')]/span)[position()=last()]"));
                String genre = movie_genre.getText().replaceAll("[^ a-zA-Z]", "");
                System.out.println("Movie Genre: " + genre);
                softAssert.assertTrue(genre.contains("Comedy") || genre.contains("Animation") || genre.contains("Horror"), "Genre is not Comedy, Animation or Drama");
                Thread.sleep(2000);

                softAssert.assertAll();
        }

        @Test
        public void testCase03() {
                SoftAssert softAssert = new SoftAssert();

                WebElement menu_button = driver.findElement(By.xpath("//button[contains(@aria-label,'Guide')]"));
                menu_button.click();

                WebElement Music = driver.findElement(By.xpath("//a[@title='Music']"));
                Music.click();

                // xpath = //div[contains(@id,'dismissible')]//a[contains(@class,'yt-lockup-metadata-view-model__title')]

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//a[contains(@class,'yt-lockup-metadata-view-model__title')])[4]//span")));

                WebElement Playlist_Name = driver.findElement(By.xpath("(//a[contains(@class,'yt-lockup-metadata-view-model__title')])[4]//span"));
                String playlist_name = Playlist_Name.getText();
                System.out.println("Playlist Name: " + playlist_name);

                WebElement Songs = driver.findElement(By.xpath("(//div[contains(@class,'yt-badge-shape__text')])[4]"));
                String songs = Songs.getText().replaceAll("[^0-9]", "");
                Integer num_songs = Integer.parseInt(songs);
                System.out.println("Number of Songs: " + num_songs);

                softAssert.assertTrue(num_songs <= 50, "Number of songs is greater than 50");

                softAssert.assertAll();
        }

        @Test
        public void testCase04() throws InterruptedException{

                WebElement menu_button = driver.findElement(By.xpath("//button[contains(@aria-label,'Guide')]"));
                menu_button.click();
                Thread.sleep(2000);

                WebElement Show_more = driver.findElement(By.xpath("//a[@title='Show more']"));
                Show_more.click();
                Thread.sleep(2000);

                WebElement News = driver.findElement(By.xpath("//a[@title='News']"));
                News.click();
                Thread.sleep(2000);

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='home-content-text']/span)[1]")));

                List<WebElement> news_title = driver.findElements(By.xpath("//div[contains(@class,'ytd-post-renderer')]//div[@id='author']/a/span"));
                List<WebElement> news_body = driver.findElements(By.xpath("//yt-formatted-string[@id='home-content-text']//span[normalize-space()]"));
                List<WebElement> likes = driver.findElements(By.xpath("//div[contains(@class,'ytd-post-renderer')]//span[@id='vote-count-middle']"));
                
                int likes_count = 0;

                for(int i=0; i<=2; i++){
                        String news = news_title.get(i).getText();
                        System.out.println("News Header" + (i + 1) + ": " + news);

                        String news_content = news_body.get(i).getText();
                        System.out.println("News Body" + (i + 1) + ": " + news_content);

                        String like = likes.get(i).getText();
                        // Integer num_likes = Integer.parseInt(like.replaceAll("[^0-9]", ""));

                        String numericLike = like.replaceAll("[^0-9]", "");

                        int num_likes = 0;

                        if (!numericLike.isEmpty()) {
                        num_likes = Integer.parseInt(numericLike);
                        }

                        likes_count += num_likes;
                }

                System.out.println("Total Likes: " + likes_count);
                Thread.sleep(2000);

        }








        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }

        @BeforeMethod
        public void OpenURL() {
                driver.get("https://www.youtube.com/");
        }
}