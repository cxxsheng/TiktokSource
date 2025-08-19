package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class VideoScaleAnimState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoScaleAnimState[] $VALUES;
    public static final VideoScaleAnimState COMPLETED;
    public static final VideoScaleAnimState INITIAL;
    public static final VideoScaleAnimState RUNNING;

    public static EnumEntries<VideoScaleAnimState> getEntries() {
        return $ENTRIES;
    }

    public static VideoScaleAnimState[] values() {
        return (VideoScaleAnimState[]) $VALUES.clone();
    }

    static {
        VideoScaleAnimState videoScaleAnimState = new VideoScaleAnimState("INITIAL", 0);
        INITIAL = videoScaleAnimState;
        VideoScaleAnimState videoScaleAnimState2 = new VideoScaleAnimState("RUNNING", 1);
        RUNNING = videoScaleAnimState2;
        VideoScaleAnimState videoScaleAnimState3 = new VideoScaleAnimState("COMPLETED", 2);
        COMPLETED = videoScaleAnimState3;
        VideoScaleAnimState[] videoScaleAnimStateArr = {videoScaleAnimState, videoScaleAnimState2, videoScaleAnimState3};
        $VALUES = videoScaleAnimStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoScaleAnimStateArr);
    }

    public static VideoScaleAnimState valueOf(String str) {
        return (VideoScaleAnimState) Enum.valueOf(VideoScaleAnimState.class, str);
    }

    public VideoScaleAnimState(String str, int i) {
    }
}
