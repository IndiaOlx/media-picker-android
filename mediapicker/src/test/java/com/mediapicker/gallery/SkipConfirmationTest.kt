package com.mediapicker.gallery

import com.mediapicker.gallery.domain.entity.Rule
import com.mediapicker.gallery.domain.entity.Validation
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SkipConfirmationTest {

    private fun builder(maxPhotos: Int, maxVideos: Int = 2) =
        GalleryConfig.GalleryConfigBuilder("authority").validation(
            Validation.ValidationBuilder()
                .setMaxPhotoSelection(Rule.MaxPhotoSelection(maxPhotos, "max"))
                .setMaxVideoSelection(Rule.MaxVideoSelection(maxVideos, "max"))
                .build()
        )

    @Test
    fun `skips only when enabled and a single photo is allowed`() {
        assertTrue(builder(1).skipConfirmationSelection(true).build().shouldSkipConfirmation())
        assertFalse(builder(2).skipConfirmationSelection(true).build().shouldSkipConfirmation())
        assertFalse(builder(1).build().shouldSkipConfirmation())
    }

    @Test
    fun `video skip depends on the video limit`() {
        assertTrue(builder(1, 1).skipConfirmationSelection(true).build().shouldSkipVideoConfirmation())
        assertFalse(builder(1, 2).skipConfirmationSelection(true).build().shouldSkipVideoConfirmation())
        assertFalse(builder(1, 1).build().shouldSkipVideoConfirmation())
    }

    @Test
    fun `gallery save is skipped only when disabled and confirmation is skipped`() {
        assertTrue(builder(1).skipConfirmationSelection(true).saveToGallery(false).build().shouldSkipSavingToGallery())
        assertFalse(builder(1).skipConfirmationSelection(true).build().shouldSkipSavingToGallery())
        assertFalse(builder(1).saveToGallery(false).build().shouldSkipSavingToGallery())
    }
}
