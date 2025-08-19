package com.bytedance.ies.ugc.aweme.classroom.player.fullscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class VideoScreenState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoScreenState[] $VALUES;
    public static final VideoScreenState ENTERING_FULL;
    public static final VideoScreenState EXITING_FULL;
    public static final VideoScreenState FULL;
    public static final VideoScreenState HALF;

    public static EnumEntries<VideoScreenState> getEntries() {
        return $ENTRIES;
    }

    public static VideoScreenState[] values() {
        return (VideoScreenState[]) $VALUES.clone();
    }

    static {
        VideoScreenState videoScreenState = new VideoScreenState("HALF", 0);
        HALF = videoScreenState;
        VideoScreenState videoScreenState2 = new VideoScreenState("ENTERING_FULL", 1);
        ENTERING_FULL = videoScreenState2;
        VideoScreenState videoScreenState3 = new VideoScreenState("FULL", 2);
        FULL = videoScreenState3;
        VideoScreenState videoScreenState4 = new VideoScreenState("EXITING_FULL", 3);
        EXITING_FULL = videoScreenState4;
        VideoScreenState[] videoScreenStateArr = {videoScreenState, videoScreenState2, videoScreenState3, videoScreenState4};
        $VALUES = videoScreenStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoScreenStateArr);
    }

    public static VideoScreenState valueOf(String str) {
        return (VideoScreenState) Enum.valueOf(VideoScreenState.class, str);
    }

    public VideoScreenState(String str, int i) {
    }
}
