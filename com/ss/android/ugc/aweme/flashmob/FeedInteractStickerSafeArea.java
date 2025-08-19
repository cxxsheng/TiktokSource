package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class FeedInteractStickerSafeArea {

    @SerializedName("safe_area_left")
    public final float left = 0.2f;

    @SerializedName("safe_area_right")
    public final float right = 0.78f;

    @SerializedName("safe_area_top")
    public final float top = 0.2f;

    @SerializedName("safe_area_bottom")
    public final float bottom = 0.78f;

    @SerializedName("left_margin")
    public final float leftMargin = 8.0f;

    @SerializedName("right_margin")
    public final float rightMargin = 56.0f;

    @SerializedName("top_margin")
    public final float topMargin = 60.0f;

    @SerializedName("bottom_margin")
    public final float bottomMargin = 220.0f;

    public final float getBottom() {
        return this.bottom;
    }

    public final float getBottomMargin() {
        return this.bottomMargin;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getLeftMargin() {
        return this.leftMargin;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getRightMargin() {
        return this.rightMargin;
    }

    public final float getTop() {
        return this.top;
    }

    public final float getTopMargin() {
        return this.topMargin;
    }
}
