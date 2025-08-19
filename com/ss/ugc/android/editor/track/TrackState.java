package com.ss.ugc.android.editor.track;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class TrackState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrackState[] $VALUES;
    public static final TrackState ADJUST;
    public static final TrackState AUDIO;
    public static final TrackState AUDIORECORD;
    public static final TrackState FILTER;
    public static final TrackState NORMAL;
    public static final TrackState PIP;
    public static final TrackState STICKER;
    public static final TrackState TEXT;
    public static final TrackState VIDEOEFFECT;

    public static EnumEntries<TrackState> getEntries() {
        return $ENTRIES;
    }

    public static TrackState[] values() {
        return (TrackState[]) $VALUES.clone();
    }

    static {
        TrackState trackState = new TrackState("NORMAL", 0);
        NORMAL = trackState;
        TrackState trackState2 = new TrackState("STICKER", 1);
        STICKER = trackState2;
        TrackState trackState3 = new TrackState("TEXT", 2);
        TEXT = trackState3;
        TrackState trackState4 = new TrackState("PIP", 3);
        PIP = trackState4;
        TrackState trackState5 = new TrackState("AUDIO", 4);
        AUDIO = trackState5;
        TrackState trackState6 = new TrackState("VIDEOEFFECT", 5);
        VIDEOEFFECT = trackState6;
        TrackState trackState7 = new TrackState("AUDIORECORD", 6);
        AUDIORECORD = trackState7;
        TrackState trackState8 = new TrackState("ADJUST", 7);
        ADJUST = trackState8;
        TrackState trackState9 = new TrackState("FILTER", 8);
        FILTER = trackState9;
        TrackState[] trackStateArr = {trackState, trackState2, trackState3, trackState4, trackState5, trackState6, trackState7, trackState8, trackState9};
        $VALUES = trackStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trackStateArr);
    }

    public static TrackState valueOf(String str) {
        return (TrackState) Enum.valueOf(TrackState.class, str);
    }

    public TrackState(String str, int i) {
    }
}
