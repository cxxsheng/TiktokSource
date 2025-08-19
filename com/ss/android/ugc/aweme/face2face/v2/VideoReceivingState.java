package com.ss.android.ugc.aweme.face2face.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class VideoReceivingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoReceivingState[] $VALUES;
    public static final VideoReceivingState CANCELLED;
    public static final VideoReceivingState FINE;
    public static final VideoReceivingState PENDING;
    public static final VideoReceivingState RECEIVED;
    public static final VideoReceivingState RECEIVING;
    public static final VideoReceivingState SHOWING;

    public static EnumEntries<VideoReceivingState> getEntries() {
        return $ENTRIES;
    }

    public static VideoReceivingState[] values() {
        return (VideoReceivingState[]) $VALUES.clone();
    }

    static {
        VideoReceivingState videoReceivingState = new VideoReceivingState("PENDING", 0);
        PENDING = videoReceivingState;
        VideoReceivingState videoReceivingState2 = new VideoReceivingState("SHOWING", 1);
        SHOWING = videoReceivingState2;
        VideoReceivingState videoReceivingState3 = new VideoReceivingState("RECEIVING", 2);
        RECEIVING = videoReceivingState3;
        VideoReceivingState videoReceivingState4 = new VideoReceivingState("CANCELLED", 3);
        CANCELLED = videoReceivingState4;
        VideoReceivingState videoReceivingState5 = new VideoReceivingState("RECEIVED", 4);
        RECEIVED = videoReceivingState5;
        VideoReceivingState videoReceivingState6 = new VideoReceivingState("FINE", 5);
        FINE = videoReceivingState6;
        VideoReceivingState[] videoReceivingStateArr = {videoReceivingState, videoReceivingState2, videoReceivingState3, videoReceivingState4, videoReceivingState5, videoReceivingState6};
        $VALUES = videoReceivingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoReceivingStateArr);
    }

    public static VideoReceivingState valueOf(String str) {
        return (VideoReceivingState) Enum.valueOf(VideoReceivingState.class, str);
    }

    public VideoReceivingState(String str, int i) {
    }
}
