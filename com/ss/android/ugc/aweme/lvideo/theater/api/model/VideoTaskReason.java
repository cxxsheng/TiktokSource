package com.ss.android.ugc.aweme.lvideo.theater.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class VideoTaskReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoTaskReason[] $VALUES;
    public static final VideoTaskReason BUFFER_END;
    public static final VideoTaskReason BUFFER_START;
    public static final VideoTaskReason COMPLETE;
    public static final VideoTaskReason FIRST_FRAME;
    public static final VideoTaskReason INIT;
    public static final VideoTaskReason LYNX;
    public static final VideoTaskReason PAUSE_PLAY;
    public static final VideoTaskReason RESUME_PLAY;
    public static final VideoTaskReason STOP;
    public final String reason;

    public static EnumEntries<VideoTaskReason> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static VideoTaskReason[] values() {
        return (VideoTaskReason[]) $VALUES.clone();
    }

    static {
        VideoTaskReason videoTaskReason = new VideoTaskReason("INIT", 0, "init");
        INIT = videoTaskReason;
        VideoTaskReason videoTaskReason2 = new VideoTaskReason("FIRST_FRAME", 1, "first_frame");
        FIRST_FRAME = videoTaskReason2;
        VideoTaskReason videoTaskReason3 = new VideoTaskReason("PAUSE_PLAY", 2, "pause");
        PAUSE_PLAY = videoTaskReason3;
        VideoTaskReason videoTaskReason4 = new VideoTaskReason("RESUME_PLAY", 3, "resume");
        RESUME_PLAY = videoTaskReason4;
        VideoTaskReason videoTaskReason5 = new VideoTaskReason("BUFFER_START", 4, "buffer_start");
        BUFFER_START = videoTaskReason5;
        VideoTaskReason videoTaskReason6 = new VideoTaskReason("BUFFER_END", 5, "buffer_end");
        BUFFER_END = videoTaskReason6;
        VideoTaskReason videoTaskReason7 = new VideoTaskReason("STOP", 6, "stop");
        STOP = videoTaskReason7;
        VideoTaskReason videoTaskReason8 = new VideoTaskReason("COMPLETE", 7, "complete");
        COMPLETE = videoTaskReason8;
        VideoTaskReason videoTaskReason9 = new VideoTaskReason("LYNX", 8, "lynx");
        LYNX = videoTaskReason9;
        VideoTaskReason[] videoTaskReasonArr = {videoTaskReason, videoTaskReason2, videoTaskReason3, videoTaskReason4, videoTaskReason5, videoTaskReason6, videoTaskReason7, videoTaskReason8, videoTaskReason9};
        $VALUES = videoTaskReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoTaskReasonArr);
    }

    public static VideoTaskReason valueOf(String str) {
        return (VideoTaskReason) Enum.valueOf(VideoTaskReason.class, str);
    }

    public VideoTaskReason(String str, int i, String str2) {
        this.reason = str2;
    }
}
