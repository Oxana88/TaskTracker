import os
from pathlib import Path

import pytest
from appium import webdriver
from appium.options.android import UiAutomator2Options


@pytest.fixture
def driver():
    apk_path = os.getenv("TASK_TRACKER_APK")

    if not apk_path:
        pytest.fail("Не задана переменная TASK_TRACKER_APK с путём к APK.")

    apk_file = Path(apk_path).expanduser().resolve()

    if not apk_file.is_file():
        pytest.fail(f"APK не найден: {apk_file}")

    options = UiAutomator2Options()
    options.platform_name = "Android"
    options.automation_name = "UiAutomator2"
    options.device_name = "Android Emulator"
    options.app = str(apk_file)

    appium_url = os.getenv(
        "APPIUM_URL",
        "http://127.0.0.1:4723",
    )

    app_driver = webdriver.Remote(
        command_executor=appium_url,
        options=options,
    )

    yield app_driver

    app_driver.quit()
