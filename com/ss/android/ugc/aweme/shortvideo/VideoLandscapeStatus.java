package com.ss.android.ugc.aweme.shortvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VideoLandscapeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoLandscapeStatus[] $VALUES;
    public static final VideoLandscapeStatus FAKE_LANDSCAPE;
    public static final VideoLandscapeStatus LANDSCAPE;
    public static final VideoLandscapeStatus PORTRAIT;
    public final int value;

    public static EnumEntries<VideoLandscapeStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VideoLandscapeStatus[] values() {
        return (VideoLandscapeStatus[]) $VALUES.clone();
    }

    static {
        VideoLandscapeStatus videoLandscapeStatus = new VideoLandscapeStatus("LANDSCAPE", 0, 1);
        LANDSCAPE = videoLandscapeStatus;
        VideoLandscapeStatus videoLandscapeStatus2 = new VideoLandscapeStatus("PORTRAIT", 1, 2);
        PORTRAIT = videoLandscapeStatus2;
        VideoLandscapeStatus videoLandscapeStatus3 = new VideoLandscapeStatus("FAKE_LANDSCAPE", 2, 3);
        FAKE_LANDSCAPE = videoLandscapeStatus3;
        VideoLandscapeStatus[] videoLandscapeStatusArr = {videoLandscapeStatus, videoLandscapeStatus2, videoLandscapeStatus3};
        $VALUES = videoLandscapeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoLandscapeStatusArr);
    }

    public static VideoLandscapeStatus valueOf(String str) {
        return (VideoLandscapeStatus) Enum.valueOf(VideoLandscapeStatus.class, str);
    }

    public VideoLandscapeStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
