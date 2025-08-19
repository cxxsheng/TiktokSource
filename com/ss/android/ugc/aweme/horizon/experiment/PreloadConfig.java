package com.ss.android.ugc.aweme.horizon.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes28.dex */
public final class PreloadConfig implements Serializable {

    @SerializedName("preload_image_vertical_pre_item_count")
    public int verticalPreItemCount = 1;

    @SerializedName("preload_image_vertical_next_item_count")
    public int verticalNextItemCount = 2;

    @SerializedName("preload_image_vertical_first_page_photo_count")
    public int verticalFirstPagePhotoCount = 1;

    @SerializedName("preload_image_horizontal_first_item_count")
    public int horizontalFirstItemCount = 2;

    @SerializedName("preload_image_horizontal_next_item_count")
    public int horizontalNextItemCount = 2;

    public final int getHorizontalFirstItemCount() {
        return this.horizontalFirstItemCount;
    }

    public final int getHorizontalNextItemCount() {
        return this.horizontalNextItemCount;
    }

    public final int getVerticalFirstPagePhotoCount() {
        return this.verticalFirstPagePhotoCount;
    }

    public final int getVerticalNextItemCount() {
        return this.verticalNextItemCount;
    }

    public final int getVerticalPreItemCount() {
        return this.verticalPreItemCount;
    }

    public final void setHorizontalFirstItemCount(int i) {
        this.horizontalFirstItemCount = i;
    }

    public final void setHorizontalNextItemCount(int i) {
        this.horizontalNextItemCount = i;
    }

    public final void setVerticalFirstPagePhotoCount(int i) {
        this.verticalFirstPagePhotoCount = i;
    }

    public final void setVerticalNextItemCount(int i) {
        this.verticalNextItemCount = i;
    }

    public final void setVerticalPreItemCount(int i) {
        this.verticalPreItemCount = i;
    }
}
