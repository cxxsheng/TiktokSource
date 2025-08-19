package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class VideoSmartChapterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoSmartChapterType[] $VALUES;
    public static final VideoSmartChapterType Async;
    public static final VideoSmartChapterType Invalid;
    public static final VideoSmartChapterType Manual;
    public static final VideoSmartChapterType Sync;

    public static EnumEntries<VideoSmartChapterType> getEntries() {
        return $ENTRIES;
    }

    public static VideoSmartChapterType[] values() {
        return (VideoSmartChapterType[]) $VALUES.clone();
    }

    static {
        VideoSmartChapterType videoSmartChapterType = new VideoSmartChapterType("Async", 0);
        Async = videoSmartChapterType;
        VideoSmartChapterType videoSmartChapterType2 = new VideoSmartChapterType("Sync", 1);
        Sync = videoSmartChapterType2;
        VideoSmartChapterType videoSmartChapterType3 = new VideoSmartChapterType("Invalid", 2);
        Invalid = videoSmartChapterType3;
        VideoSmartChapterType videoSmartChapterType4 = new VideoSmartChapterType("Manual", 3);
        Manual = videoSmartChapterType4;
        VideoSmartChapterType[] videoSmartChapterTypeArr = {videoSmartChapterType, videoSmartChapterType2, videoSmartChapterType3, videoSmartChapterType4};
        $VALUES = videoSmartChapterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoSmartChapterTypeArr);
    }

    public static VideoSmartChapterType valueOf(String str) {
        return (VideoSmartChapterType) Enum.valueOf(VideoSmartChapterType.class, str);
    }

    public VideoSmartChapterType(String str, int i) {
    }
}
