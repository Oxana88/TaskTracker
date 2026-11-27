from uuid import uuid4

from appium.webdriver.common.appiumby import AppiumBy
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.support.ui import WebDriverWait


def unique_task_name():
    return f"task-{uuid4().hex[:8]}"


def add_task(driver, title):
    wait = WebDriverWait(driver, 10)

    input_field = wait.until(
        EC.visibility_of_element_located(
            (AppiumBy.ACCESSIBILITY_ID, "task_input")
        )
    )
    input_field.click()
    driver.execute_script("mobile: type", {"text": title})

    add_button = wait.until(
        EC.element_to_be_clickable(
            (AppiumBy.ACCESSIBILITY_ID, "add_task_button")
        )
    )
    add_button.click()

    return wait


def test_user_can_add_task(driver):
    title = unique_task_name()
    wait = add_task(driver, title)

    task = wait.until(
        EC.visibility_of_element_located(
            (AppiumBy.ACCESSIBILITY_ID, f"task_{title}")
        )
    )

    assert task.is_displayed()


def test_user_can_complete_task(driver):
    title = unique_task_name()
    wait = add_task(driver, title)

    complete_button = wait.until(
        EC.element_to_be_clickable(
            (AppiumBy.ACCESSIBILITY_ID, f"complete_{title}")
        )
    )
    complete_button.click()

    completed_tab = wait.until(
        EC.element_to_be_clickable(
            (AppiumBy.ACCESSIBILITY_ID, "tab_completed")
        )
    )
    completed_tab.click()

    completed_task = wait.until(
        EC.visibility_of_element_located(
            (AppiumBy.ACCESSIBILITY_ID, f"task_{title}")
        )
    )

    assert completed_task.is_displayed()


def test_all_and_completed_tabs_filter_tasks(driver):
    title = unique_task_name()
    wait = add_task(driver, title)

    task_locator = (
        AppiumBy.ACCESSIBILITY_ID,
        f"task_{title}",
    )

    all_tab = wait.until(
        EC.element_to_be_clickable(
            (AppiumBy.ACCESSIBILITY_ID, "tab_all")
        )
    )
    all_tab.click()

    wait.until(
        EC.visibility_of_element_located(task_locator)
    )

    completed_tab = wait.until(
        EC.element_to_be_clickable(
            (AppiumBy.ACCESSIBILITY_ID, "tab_completed")
        )
    )
    completed_tab.click()

    # Незавершённая задача не должна отображаться во вкладке Completed.
    wait.until(
        EC.invisibility_of_element_located(task_locator)
    )

    all_tab = wait.until(
        EC.element_to_be_clickable(
            (AppiumBy.ACCESSIBILITY_ID, "tab_all")
        )
    )
    all_tab.click()

    complete_button = wait.until(
        EC.element_to_be_clickable(
            (AppiumBy.ACCESSIBILITY_ID, f"complete_{title}")
        )
    )
    complete_button.click()

    completed_tab = wait.until(
        EC.element_to_be_clickable(
            (AppiumBy.ACCESSIBILITY_ID, "tab_completed")
        )
    )
    completed_tab.click()

    completed_task = wait.until(
        EC.visibility_of_element_located(task_locator)
    )

    assert completed_task.is_displayed()