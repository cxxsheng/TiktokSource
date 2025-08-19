package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public final class FlashAvatarsConfig {

    @SerializedName("avatars_margin_bottom")
    public final float avatarsMarginBottom;

    @SerializedName("avatars_margin_left")
    public final float avatarsMarginLeft;

    @SerializedName("avatars_margin_right")
    public final float avatarsMarginRight;

    @SerializedName("avatars_pic_show")
    public final boolean avatarsPicShow = true;

    @SerializedName("avatars_user_count_show")
    public final boolean avatarsUserCountShow = true;

    @SerializedName("avatars_user_count_color")
    public final String avatarsUserCountColor = "BFFFFFFF";

    @SerializedName("avatars_margin_android_top")
    public final float avatarsMarginTop = 10.0f;

    public final float getAvatarsMarginBottom() {
        return this.avatarsMarginBottom;
    }

    public final float getAvatarsMarginLeft() {
        return this.avatarsMarginLeft;
    }

    public final float getAvatarsMarginRight() {
        return this.avatarsMarginRight;
    }

    public final float getAvatarsMarginTop() {
        return this.avatarsMarginTop;
    }

    public final boolean getAvatarsPicShow() {
        return this.avatarsPicShow;
    }

    public final String getAvatarsUserCountColor() {
        return this.avatarsUserCountColor;
    }

    public final boolean getAvatarsUserCountShow() {
        return this.avatarsUserCountShow;
    }
}
