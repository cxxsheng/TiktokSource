package com.ss.android.ugc.aweme.videoquality.watch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class VideoQualityPreEditReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoQualityPreEditReason[] $VALUES;
    public static final VideoQualityPreEditReason LIVE_PHOTO_SEPARATE;
    public static final VideoQualityPreEditReason NOT_FAST_IMPORT;
    public static final VideoQualityPreEditReason VIDEO_TO_IMAGE;

    public static EnumEntries<VideoQualityPreEditReason> getEntries() {
        return $ENTRIES;
    }

    public static VideoQualityPreEditReason[] values() {
        return (VideoQualityPreEditReason[]) $VALUES.clone();
    }

    static {
        VideoQualityPreEditReason videoQualityPreEditReason = new VideoQualityPreEditReason("NOT_FAST_IMPORT", 0);
        NOT_FAST_IMPORT = videoQualityPreEditReason;
        VideoQualityPreEditReason videoQualityPreEditReason2 = new VideoQualityPreEditReason("VIDEO_TO_IMAGE", 1);
        VIDEO_TO_IMAGE = videoQualityPreEditReason2;
        VideoQualityPreEditReason videoQualityPreEditReason3 = new VideoQualityPreEditReason("LIVE_PHOTO_SEPARATE", 2);
        LIVE_PHOTO_SEPARATE = videoQualityPreEditReason3;
        VideoQualityPreEditReason[] videoQualityPreEditReasonArr = {videoQualityPreEditReason, videoQualityPreEditReason2, videoQualityPreEditReason3};
        $VALUES = videoQualityPreEditReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoQualityPreEditReasonArr);
    }

    public static VideoQualityPreEditReason valueOf(String str) {
        return (VideoQualityPreEditReason) Enum.valueOf(VideoQualityPreEditReason.class, str);
    }

    public VideoQualityPreEditReason(String str, int i) {
    }
}
