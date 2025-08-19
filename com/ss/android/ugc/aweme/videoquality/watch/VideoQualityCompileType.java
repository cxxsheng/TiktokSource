package com.ss.android.ugc.aweme.videoquality.watch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VideoQualityCompileType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoQualityCompileType[] $VALUES;
    public static final VideoQualityCompileType ALL;
    public static final VideoQualityCompileType IMAGE;
    public static final VideoQualityCompileType VIDEO;

    public static EnumEntries<VideoQualityCompileType> getEntries() {
        return $ENTRIES;
    }

    public static VideoQualityCompileType[] values() {
        return (VideoQualityCompileType[]) $VALUES.clone();
    }

    static {
        VideoQualityCompileType videoQualityCompileType = new VideoQualityCompileType("VIDEO", 0);
        VIDEO = videoQualityCompileType;
        VideoQualityCompileType videoQualityCompileType2 = new VideoQualityCompileType("IMAGE", 1);
        IMAGE = videoQualityCompileType2;
        VideoQualityCompileType videoQualityCompileType3 = new VideoQualityCompileType("ALL", 2);
        ALL = videoQualityCompileType3;
        VideoQualityCompileType[] videoQualityCompileTypeArr = {videoQualityCompileType, videoQualityCompileType2, videoQualityCompileType3};
        $VALUES = videoQualityCompileTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoQualityCompileTypeArr);
    }

    public static VideoQualityCompileType valueOf(String str) {
        return (VideoQualityCompileType) Enum.valueOf(VideoQualityCompileType.class, str);
    }

    public VideoQualityCompileType(String str, int i) {
    }
}
