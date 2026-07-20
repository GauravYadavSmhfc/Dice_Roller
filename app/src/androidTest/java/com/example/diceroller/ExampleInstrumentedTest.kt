package com.example.diceroller

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test


class DiceRollerUiTest{
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    //verifying if roll btn exist
    fun dice_roll_test(){
        composeTestRule.onNodeWithText("Roll").assertIsDisplayed()
    }
    @Test
    //finding dice image
    fun dice_roll_button_test(){
        //considering defalt value to 1
        composeTestRule.onNodeWithContentDescription("1").assertIsDisplayed()
//click on roll btn
        composeTestRule.onNodeWithText("Roll").performClick()


        val possibleDescription = listOf("1","2","3","4","5","6")
        var validDiceFaceFound = false
        for (desc in possibleDescription) {
            try {
                composeTestRule.onNodeWithContentDescription(desc).assertIsDisplayed()
                validDiceFaceFound = true
                break
            } catch (e: AssertionError) {
                // Continue checking other possible dice values
            }
        }

        assert(validDiceFaceFound) { "No valid dice image description (1-6) found after rolling!" }

    }
}
