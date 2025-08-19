package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class VideoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoType[] $VALUES;
    public static final VideoType AWEME;
    public static final VideoType LONG_VIDEO;
    public static final VideoType MIX;
    public static final VideoType SERIES;
    public final int type;

    public static EnumEntries<VideoType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static VideoType[] values() {
        return (VideoType[]) $VALUES.clone();
    }

    static {
        VideoType videoType = new VideoType("AWEME", 0, 2);
        AWEME = videoType;
        VideoType videoType2 = new VideoType("LONG_VIDEO", 1, 3);
        LONG_VIDEO = videoType2;
        VideoType videoType3 = new VideoType("SERIES", 2, 4);
        SERIES = videoType3;
        VideoType videoType4 = new VideoType("MIX", 3, 5);
        MIX = videoType4;
        VideoType[] videoTypeArr = {videoType, videoType2, videoType3, videoType4};
        $VALUES = videoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoTypeArr);
    }

    public static VideoType valueOf(String str) {
        return (VideoType) Enum.valueOf(VideoType.class, str);
    }

    public VideoType(String str, int i, int i2) {
        this.type = i2;
    }
}
