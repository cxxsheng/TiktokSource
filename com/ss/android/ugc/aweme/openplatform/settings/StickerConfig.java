package com.ss.android.ugc.aweme.openplatform.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes5.dex */
public final class StickerConfig {

    @SerializedName("custom_open")
    public final int customOpen;

    @SerializedName("hashtag_open")
    public final int hashTagOpen;

    @SerializedName("mention_open")
    public final int mentionOpen;

    @SerializedName("open")
    public final int open;

    @SerializedName("poi_effect_styles")
    public final List<String> poiEffectStyles;

    @SerializedName("poi_open")
    public final int poiOpen;

    @SerializedName("quick_flash_location_open")
    public final int quickFlashLocationOpen;

    @SerializedName("quick_flash_open")
    public final int quickFlashStickerOpen;

    @SerializedName("quick_flash_title_max_length")
    public final int quickFlashStickerTitleMaxLength;

    public final int getCustomOpen() {
        return this.customOpen;
    }

    public final int getHashTagOpen() {
        return this.hashTagOpen;
    }

    public final int getMentionOpen() {
        return this.mentionOpen;
    }

    public final int getOpen() {
        return this.open;
    }

    public final List<String> getPoiEffectStyles() {
        return this.poiEffectStyles;
    }

    public final int getPoiOpen() {
        return this.poiOpen;
    }

    public final int getQuickFlashLocationOpen() {
        return this.quickFlashLocationOpen;
    }

    public final int getQuickFlashStickerOpen() {
        return this.quickFlashStickerOpen;
    }

    public final int getQuickFlashStickerTitleMaxLength() {
        return this.quickFlashStickerTitleMaxLength;
    }

    public StickerConfig() {
        this(1, 1, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("1231970", "945714", "949088", "949086", "949087", "949085", "943416", "934324", "934322", "934326", "945708", "945710", "945712"), 1, 20, 0);
    }

    public StickerConfig(int i, int i2, int i3, int i4, int i5, List<String> list, int i6, int i7, int i8) {
        this.open = i;
        this.hashTagOpen = i2;
        this.mentionOpen = i3;
        this.customOpen = i4;
        this.poiOpen = i5;
        this.poiEffectStyles = list;
        this.quickFlashStickerOpen = i6;
        this.quickFlashStickerTitleMaxLength = i7;
        this.quickFlashLocationOpen = i8;
    }
}
