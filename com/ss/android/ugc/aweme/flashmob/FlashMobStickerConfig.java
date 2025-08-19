package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public final class FlashMobStickerConfig {

    @SerializedName("has_avatars")
    public final boolean hasAvatars;

    @SerializedName("has_join_btn")
    public final boolean hasJoinBtn;

    @SerializedName("sticker_min_width")
    public final float stickerMinWidth;

    @SerializedName("sticker_bg_color")
    public final String stickerBgColor = "CCFFFFFF";

    @SerializedName("sticker_bg_radius")
    public final float stickerBgRadius = 12.0f;

    @SerializedName("has_flash_tips")
    public final boolean hasFlashTips = true;

    @SerializedName("sticker_max_width")
    public final float stickerMaxWidth = 356.0f;

    public final boolean getHasAvatars() {
        return this.hasAvatars;
    }

    public final boolean getHasFlashTips() {
        return this.hasFlashTips;
    }

    public final boolean getHasJoinBtn() {
        return this.hasJoinBtn;
    }

    public final String getStickerBgColor() {
        return this.stickerBgColor;
    }

    public final float getStickerBgRadius() {
        return this.stickerBgRadius;
    }

    public final float getStickerMaxWidth() {
        return this.stickerMaxWidth;
    }

    public final float getStickerMinWidth() {
        return this.stickerMinWidth;
    }
}
