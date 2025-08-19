package com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class VideoPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoPlayState[] $VALUES;
    public static final VideoPlayState ERROR;
    public static final VideoPlayState IDLE;
    public static final VideoPlayState LOADING;
    public static final VideoPlayState PAUSE;
    public static final VideoPlayState PLAY;
    public static final VideoPlayState PREPARE;

    public static EnumEntries<VideoPlayState> getEntries() {
        return $ENTRIES;
    }

    public static VideoPlayState[] values() {
        return (VideoPlayState[]) $VALUES.clone();
    }

    static {
        VideoPlayState videoPlayState = new VideoPlayState("IDLE", 0);
        IDLE = videoPlayState;
        VideoPlayState videoPlayState2 = new VideoPlayState("PREPARE", 1);
        PREPARE = videoPlayState2;
        VideoPlayState videoPlayState3 = new VideoPlayState("PLAY", 2);
        PLAY = videoPlayState3;
        VideoPlayState videoPlayState4 = new VideoPlayState("PAUSE", 3);
        PAUSE = videoPlayState4;
        VideoPlayState videoPlayState5 = new VideoPlayState("LOADING", 4);
        LOADING = videoPlayState5;
        VideoPlayState videoPlayState6 = new VideoPlayState("ERROR", 5);
        ERROR = videoPlayState6;
        VideoPlayState[] videoPlayStateArr = {videoPlayState, videoPlayState2, videoPlayState3, videoPlayState4, videoPlayState5, videoPlayState6};
        $VALUES = videoPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoPlayStateArr);
    }

    public static VideoPlayState valueOf(String str) {
        return (VideoPlayState) Enum.valueOf(VideoPlayState.class, str);
    }

    public VideoPlayState(String str, int i) {
    }
}
