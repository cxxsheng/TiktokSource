package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C1091000eO7;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class VideoSearchBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoSearchBarType[] $VALUES;
    public static final VideoSearchBarType ALL;
    public static final C1091000eO7 Companion;
    public static final VideoSearchBarType FEED_BOTTOM_BAR;
    public static final VideoSearchBarType LONG_PRESS_ENTRY;
    public final int value;

    public static EnumEntries<VideoSearchBarType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VideoSearchBarType[] values() {
        return (VideoSearchBarType[]) $VALUES.clone();
    }

    static {
        VideoSearchBarType videoSearchBarType = new VideoSearchBarType("FEED_BOTTOM_BAR", 0, 1);
        FEED_BOTTOM_BAR = videoSearchBarType;
        VideoSearchBarType videoSearchBarType2 = new VideoSearchBarType("LONG_PRESS_ENTRY", 1, 2);
        LONG_PRESS_ENTRY = videoSearchBarType2;
        VideoSearchBarType videoSearchBarType3 = new VideoSearchBarType("ALL", 2, 3);
        ALL = videoSearchBarType3;
        VideoSearchBarType[] videoSearchBarTypeArr = {videoSearchBarType, videoSearchBarType2, videoSearchBarType3};
        $VALUES = videoSearchBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoSearchBarTypeArr);
        Companion = new C1091000eO7();
    }

    public static VideoSearchBarType valueOf(String str) {
        return (VideoSearchBarType) Enum.valueOf(VideoSearchBarType.class, str);
    }

    public VideoSearchBarType(String str, int i, int i2) {
        this.value = i2;
    }
}
