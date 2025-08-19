package com.ss.android.ugc.aweme.bullet;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class VideoTranscodeTiming {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoTranscodeTiming[] $VALUES;
    public static final VideoTranscodeTiming CLICK_VIDEO_TRANSCODE;
    public static final VideoTranscodeTiming ON_FCP;
    public static final VideoTranscodeTiming ON_PAGE_FINISHED;
    public final String value;

    public static EnumEntries<VideoTranscodeTiming> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static VideoTranscodeTiming[] values() {
        return (VideoTranscodeTiming[]) $VALUES.clone();
    }

    static {
        VideoTranscodeTiming videoTranscodeTiming = new VideoTranscodeTiming("ON_FCP", 0, "onFCP");
        ON_FCP = videoTranscodeTiming;
        VideoTranscodeTiming videoTranscodeTiming2 = new VideoTranscodeTiming("ON_PAGE_FINISHED", 1, "onPageFinished");
        ON_PAGE_FINISHED = videoTranscodeTiming2;
        VideoTranscodeTiming videoTranscodeTiming3 = new VideoTranscodeTiming("CLICK_VIDEO_TRANSCODE", 2, "clickVideoTranscode");
        CLICK_VIDEO_TRANSCODE = videoTranscodeTiming3;
        VideoTranscodeTiming[] videoTranscodeTimingArr = {videoTranscodeTiming, videoTranscodeTiming2, videoTranscodeTiming3};
        $VALUES = videoTranscodeTimingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoTranscodeTimingArr);
    }

    public static VideoTranscodeTiming valueOf(String str) {
        return (VideoTranscodeTiming) Enum.valueOf(VideoTranscodeTiming.class, str);
    }

    public VideoTranscodeTiming(String str, int i, String str2) {
        this.value = str2;
    }
}
