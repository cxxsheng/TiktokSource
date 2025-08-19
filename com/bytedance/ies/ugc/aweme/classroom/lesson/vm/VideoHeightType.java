package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class VideoHeightType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoHeightType[] $VALUES;
    public static final VideoHeightType DEFAULT_HEIGHT;
    public static final VideoHeightType MIN_HEIGHT;

    public static EnumEntries<VideoHeightType> getEntries() {
        return $ENTRIES;
    }

    public static VideoHeightType[] values() {
        return (VideoHeightType[]) $VALUES.clone();
    }

    static {
        VideoHeightType videoHeightType = new VideoHeightType("MIN_HEIGHT", 0);
        MIN_HEIGHT = videoHeightType;
        VideoHeightType videoHeightType2 = new VideoHeightType("DEFAULT_HEIGHT", 1);
        DEFAULT_HEIGHT = videoHeightType2;
        VideoHeightType[] videoHeightTypeArr = {videoHeightType, videoHeightType2};
        $VALUES = videoHeightTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoHeightTypeArr);
    }

    public static VideoHeightType valueOf(String str) {
        return (VideoHeightType) Enum.valueOf(VideoHeightType.class, str);
    }

    public VideoHeightType(String str, int i) {
    }
}
