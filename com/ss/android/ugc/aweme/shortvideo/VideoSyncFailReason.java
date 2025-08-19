package com.ss.android.ugc.aweme.shortvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class VideoSyncFailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoSyncFailReason[] $VALUES;
    public static final VideoSyncFailReason API_MALFUNCTION;
    public static final VideoSyncFailReason OTHER_REASONS;
    public static final VideoSyncFailReason PRIVATE_VIDEO;
    public final String value;

    public static EnumEntries<VideoSyncFailReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static VideoSyncFailReason[] values() {
        return (VideoSyncFailReason[]) $VALUES.clone();
    }

    static {
        VideoSyncFailReason videoSyncFailReason = new VideoSyncFailReason("PRIVATE_VIDEO", 0, "private_video");
        PRIVATE_VIDEO = videoSyncFailReason;
        VideoSyncFailReason videoSyncFailReason2 = new VideoSyncFailReason("API_MALFUNCTION", 1, "api_malfunction");
        API_MALFUNCTION = videoSyncFailReason2;
        VideoSyncFailReason videoSyncFailReason3 = new VideoSyncFailReason("OTHER_REASONS", 2, "other_reasons");
        OTHER_REASONS = videoSyncFailReason3;
        VideoSyncFailReason[] videoSyncFailReasonArr = {videoSyncFailReason, videoSyncFailReason2, videoSyncFailReason3};
        $VALUES = videoSyncFailReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoSyncFailReasonArr);
    }

    public static VideoSyncFailReason valueOf(String str) {
        return (VideoSyncFailReason) Enum.valueOf(VideoSyncFailReason.class, str);
    }

    public VideoSyncFailReason(String str, int i, String str2) {
        this.value = str2;
    }
}
