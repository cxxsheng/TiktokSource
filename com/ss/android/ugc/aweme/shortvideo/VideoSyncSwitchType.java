package com.ss.android.ugc.aweme.shortvideo;

import com.mp4parser.iso14496.part15.SyncSampleEntry;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VideoSyncSwitchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoSyncSwitchType[] $VALUES;
    public static final VideoSyncSwitchType EXCLUSIVE;
    public static final VideoSyncSwitchType ORIGINAL;
    public static final VideoSyncSwitchType SYNC;
    public final String type;
    public final int value;

    public static EnumEntries<VideoSyncSwitchType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public final int getValue() {
        return this.value;
    }

    public static VideoSyncSwitchType[] values() {
        return (VideoSyncSwitchType[]) $VALUES.clone();
    }

    static {
        VideoSyncSwitchType videoSyncSwitchType = new VideoSyncSwitchType("SYNC", 0, 1, SyncSampleEntry.TYPE);
        SYNC = videoSyncSwitchType;
        VideoSyncSwitchType videoSyncSwitchType2 = new VideoSyncSwitchType("ORIGINAL", 1, 2, "original");
        ORIGINAL = videoSyncSwitchType2;
        VideoSyncSwitchType videoSyncSwitchType3 = new VideoSyncSwitchType("EXCLUSIVE", 2, 3, "exclusive");
        EXCLUSIVE = videoSyncSwitchType3;
        VideoSyncSwitchType[] videoSyncSwitchTypeArr = {videoSyncSwitchType, videoSyncSwitchType2, videoSyncSwitchType3};
        $VALUES = videoSyncSwitchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoSyncSwitchTypeArr);
    }

    public static VideoSyncSwitchType valueOf(String str) {
        return (VideoSyncSwitchType) Enum.valueOf(VideoSyncSwitchType.class, str);
    }

    public VideoSyncSwitchType(String str, int i, int i2, String str2) {
        this.value = i2;
        this.type = str2;
    }
}
