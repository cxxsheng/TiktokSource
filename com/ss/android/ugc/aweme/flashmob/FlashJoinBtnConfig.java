package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public final class FlashJoinBtnConfig {

    @SerializedName("sticker_join_margin_bottom")
    public final float stickerJoinMarginBottom;

    @SerializedName("sticker_join_margin_left")
    public final float stickerJoinMarginLeft;

    @SerializedName("sticker_join_margin_right")
    public final float stickerJoinMarginRight;

    @SerializedName("sticker_join_text_feed")
    public final String stickerFeedJoinText = "加入挑战";

    @SerializedName("sticker_join_text_studio")
    public final String stickerStudioJoinText = "邀请朋友";

    @SerializedName("sticker_join_line_color")
    public final String stickerJoinLineColor = "1FFFFFFF";

    @SerializedName("sticker_join_icon_show")
    public final boolean stickerJoinIconShow = true;

    @SerializedName("sticker_join_icon_url")
    public final String stickerJoinIconUrl = "";

    @SerializedName("sticker_join_text_color")
    public final String stickerJoinTextColor = "FF851D";

    @SerializedName("sticker_join_text_size")
    public final float stickerJoinTextSize = 18.0f;

    @SerializedName("sticker_join_margin_android_top")
    public final float stickerJoinMarginTop = 15.0f;

    @SerializedName("sticker_join_btn_height")
    public final float stickerJoinBtnHeight = 50.0f;

    public final String getStickerFeedJoinText() {
        return this.stickerFeedJoinText;
    }

    public final float getStickerJoinBtnHeight() {
        return this.stickerJoinBtnHeight;
    }

    public final boolean getStickerJoinIconShow() {
        return this.stickerJoinIconShow;
    }

    public final String getStickerJoinIconUrl() {
        return this.stickerJoinIconUrl;
    }

    public final String getStickerJoinLineColor() {
        return this.stickerJoinLineColor;
    }

    public final float getStickerJoinMarginBottom() {
        return this.stickerJoinMarginBottom;
    }

    public final float getStickerJoinMarginLeft() {
        return this.stickerJoinMarginLeft;
    }

    public final float getStickerJoinMarginRight() {
        return this.stickerJoinMarginRight;
    }

    public final float getStickerJoinMarginTop() {
        return this.stickerJoinMarginTop;
    }

    public final String getStickerJoinTextColor() {
        return this.stickerJoinTextColor;
    }

    public final float getStickerJoinTextSize() {
        return this.stickerJoinTextSize;
    }

    public final String getStickerStudioJoinText() {
        return this.stickerStudioJoinText;
    }
}
