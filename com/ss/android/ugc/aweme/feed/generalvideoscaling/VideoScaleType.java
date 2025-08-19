package com.ss.android.ugc.aweme.feed.generalvideoscaling;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VideoScaleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoScaleType[] $VALUES;
    public static final VideoScaleType BOTTOM;
    public static final VideoScaleType CENTER;
    public static final VideoScaleType TOP;

    public static EnumEntries<VideoScaleType> getEntries() {
        return $ENTRIES;
    }

    public static VideoScaleType[] values() {
        return (VideoScaleType[]) $VALUES.clone();
    }

    static {
        VideoScaleType videoScaleType = new VideoScaleType("CENTER", 0);
        CENTER = videoScaleType;
        VideoScaleType videoScaleType2 = new VideoScaleType("BOTTOM", 1);
        BOTTOM = videoScaleType2;
        VideoScaleType videoScaleType3 = new VideoScaleType("TOP", 2);
        TOP = videoScaleType3;
        VideoScaleType[] videoScaleTypeArr = {videoScaleType, videoScaleType2, videoScaleType3};
        $VALUES = videoScaleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoScaleTypeArr);
    }

    public static VideoScaleType valueOf(String str) {
        return (VideoScaleType) Enum.valueOf(VideoScaleType.class, str);
    }

    public VideoScaleType(String str, int i) {
    }
}
