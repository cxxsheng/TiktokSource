package com.ss.android.ugc.aweme.openplatform.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes5.dex */
public final class ShareDailyConfig {

    @SerializedName("filter_business_account")
    public final int filterBusinessAccount;

    @SerializedName("hashtag_sticker_open")
    public final int hashtagStickerOpen;

    @SerializedName("image_use_new_style")
    public final int imageUseNewStyle;

    @SerializedName("jump_priority")
    public final List<String> jumpPriority;

    @SerializedName("jump_title")
    public final String jumpTitle;

    @SerializedName("jump_title_strategy")
    public final String jumpTitleStrategy;

    @SerializedName("max_scale")
    public final float maxScale;

    @SerializedName("min_scale")
    public final float minScale;

    @SerializedName("open")
    public final int open;

    @SerializedName("show_jump_bubble")
    public final int showJumpBubble;

    @SerializedName("text_use_new_style")
    public final int textUseNewStyle;

    @SerializedName("video_duration")
    public final int videoDuration;

    @SerializedName("video_id_use_bg_music")
    public final int videoIdUseBgMusic;

    @SerializedName("video_use_new_style")
    public final int videoUseNewStyle;

    public final int getFilterBusinessAccount() {
        return this.filterBusinessAccount;
    }

    public final int getHashtagStickerOpen() {
        return this.hashtagStickerOpen;
    }

    public final int getImageUseNewStyle() {
        return this.imageUseNewStyle;
    }

    public final List<String> getJumpPriority() {
        return this.jumpPriority;
    }

    public final String getJumpTitle() {
        return this.jumpTitle;
    }

    public final String getJumpTitleStrategy() {
        return this.jumpTitleStrategy;
    }

    public final float getMaxScale() {
        return this.maxScale;
    }

    public final float getMinScale() {
        return this.minScale;
    }

    public final int getOpen() {
        return this.open;
    }

    public final int getShowJumpBubble() {
        return this.showJumpBubble;
    }

    public final int getTextUseNewStyle() {
        return this.textUseNewStyle;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public final int getVideoIdUseBgMusic() {
        return this.videoIdUseBgMusic;
    }

    public final int getVideoUseNewStyle() {
        return this.videoUseNewStyle;
    }

    public ShareDailyConfig() {
        this(1, 5, 1, 1, "settings", "查看详情", CollectionsKt__CollectionsKt.mutableListOf("microapp", "h5"), 0.4f, 0.9f, 1, 1, 0, 1, 1);
    }

    public ShareDailyConfig(int i, int i2, int i3, int i4, String str, String str2, List<String> list, float f, float f2, int i5, int i6, int i7, int i8, int i9) {
        this.open = i;
        this.videoDuration = i2;
        this.hashtagStickerOpen = i3;
        this.showJumpBubble = i4;
        this.jumpTitleStrategy = str;
        this.jumpTitle = str2;
        this.jumpPriority = list;
        this.minScale = f;
        this.maxScale = f2;
        this.videoIdUseBgMusic = i5;
        this.imageUseNewStyle = i6;
        this.videoUseNewStyle = i7;
        this.textUseNewStyle = i8;
        this.filterBusinessAccount = i9;
    }
}
