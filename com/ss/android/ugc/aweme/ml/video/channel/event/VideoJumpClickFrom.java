package com.ss.android.ugc.aweme.ml.video.channel.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VideoJumpClickFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoJumpClickFrom[] $VALUES;
    public static final VideoJumpClickFrom CLICK_FROM_NORMAL_VIDEO;
    public static final VideoJumpClickFrom CLICK_FROM_SMALL_WINDOW;

    public static EnumEntries<VideoJumpClickFrom> getEntries() {
        return $ENTRIES;
    }

    public static VideoJumpClickFrom[] values() {
        return (VideoJumpClickFrom[]) $VALUES.clone();
    }

    static {
        VideoJumpClickFrom videoJumpClickFrom = new VideoJumpClickFrom("CLICK_FROM_NORMAL_VIDEO", 0);
        CLICK_FROM_NORMAL_VIDEO = videoJumpClickFrom;
        VideoJumpClickFrom videoJumpClickFrom2 = new VideoJumpClickFrom("CLICK_FROM_SMALL_WINDOW", 1);
        CLICK_FROM_SMALL_WINDOW = videoJumpClickFrom2;
        VideoJumpClickFrom[] videoJumpClickFromArr = {videoJumpClickFrom, videoJumpClickFrom2};
        $VALUES = videoJumpClickFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoJumpClickFromArr);
    }

    public static VideoJumpClickFrom valueOf(String str) {
        return (VideoJumpClickFrom) Enum.valueOf(VideoJumpClickFrom.class, str);
    }

    public VideoJumpClickFrom(String str, int i) {
    }
}
