package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.ExtentManager;
import utils.ScreenshotUtil;

import java.lang.reflect.Field;

public class TestListener implements ITestListener {

    ExtentReports extent =
            ExtentManager.getReportObject();

    ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(
                result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.fail(result.getThrowable());

        try {

            Object currentClass =
                    result.getInstance();

            Field field =
                    result.getTestClass()
                            .getRealClass()
                            .getSuperclass()
                            .getDeclaredField("driver");

            field.setAccessible(true);

            Object driver =
                    field.get(currentClass);

            String screenshotPath =
                    ScreenshotUtil.captureScreenshot(
                            (org.openqa.selenium.WebDriver) driver,
                            result.getMethod().getMethodName());

            test.addScreenCaptureFromPath(
                    screenshotPath);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {

        extent.flush();
    }
}