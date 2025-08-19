package com.bytedance.android.xr.business.preview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VideoWindowPreviewConfig$GestureType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoWindowPreviewConfig$GestureType[] $VALUES;
    public static final VideoWindowPreviewConfig$GestureType MOVE;
    public static final VideoWindowPreviewConfig$GestureType SCALE;
    public final int value;

    public static EnumEntries<VideoWindowPreviewConfig$GestureType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VideoWindowPreviewConfig$GestureType[] values() {
        return (VideoWindowPreviewConfig$GestureType[]) $VALUES.clone();
    }

    static {
        VideoWindowPreviewConfig$GestureType videoWindowPreviewConfig$GestureType = new VideoWindowPreviewConfig$GestureType("MOVE", 0, 1);
        MOVE = videoWindowPreviewConfig$GestureType;
        VideoWindowPreviewConfig$GestureType videoWindowPreviewConfig$GestureType2 = new VideoWindowPreviewConfig$GestureType("SCALE", 1, 2);
        SCALE = videoWindowPreviewConfig$GestureType2;
        VideoWindowPreviewConfig$GestureType[] videoWindowPreviewConfig$GestureTypeArr = {videoWindowPreviewConfig$GestureType, videoWindowPreviewConfig$GestureType2};
        $VALUES = videoWindowPreviewConfig$GestureTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoWindowPreviewConfig$GestureTypeArr);
    }

    public static VideoWindowPreviewConfig$GestureType valueOf(String str) {
        return (VideoWindowPreviewConfig$GestureType) Enum.valueOf(VideoWindowPreviewConfig$GestureType.class, str);
    }

    public VideoWindowPreviewConfig$GestureType(String str, int i, int i2) {
        this.value = i2;
    }
}
