package com.ss.android.ugc.aweme.ml.video.channel.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class MLVideoChannelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MLVideoChannelType[] $VALUES;
    public static final MLVideoChannelType ORIGIN;
    public static final MLVideoChannelType PAD_HISTORY_SECOND_PAGE;
    public static final MLVideoChannelType PAD_LONG_VIDEO_FEED_DRAWER_PAGE;
    public static final MLVideoChannelType PAD_LONG_VIDEO_MAIN_PAGE;
    public final String value;

    public static EnumEntries<MLVideoChannelType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MLVideoChannelType[] values() {
        return (MLVideoChannelType[]) $VALUES.clone();
    }

    static {
        MLVideoChannelType mLVideoChannelType = new MLVideoChannelType("ORIGIN", 0, "origin");
        ORIGIN = mLVideoChannelType;
        MLVideoChannelType mLVideoChannelType2 = new MLVideoChannelType("PAD_LONG_VIDEO_MAIN_PAGE", 1, "pad_long_video_main_page");
        PAD_LONG_VIDEO_MAIN_PAGE = mLVideoChannelType2;
        MLVideoChannelType mLVideoChannelType3 = new MLVideoChannelType("PAD_HISTORY_SECOND_PAGE", 2, "pad_history_second_page");
        PAD_HISTORY_SECOND_PAGE = mLVideoChannelType3;
        MLVideoChannelType mLVideoChannelType4 = new MLVideoChannelType("PAD_LONG_VIDEO_FEED_DRAWER_PAGE", 3, "pad_long_video_full_screen_page");
        PAD_LONG_VIDEO_FEED_DRAWER_PAGE = mLVideoChannelType4;
        MLVideoChannelType[] mLVideoChannelTypeArr = {mLVideoChannelType, mLVideoChannelType2, mLVideoChannelType3, mLVideoChannelType4};
        $VALUES = mLVideoChannelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mLVideoChannelTypeArr);
    }

    public static MLVideoChannelType valueOf(String str) {
        return (MLVideoChannelType) Enum.valueOf(MLVideoChannelType.class, str);
    }

    public MLVideoChannelType(String str, int i, String str2) {
        this.value = str2;
    }
}
