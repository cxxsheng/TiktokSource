package com.ss.android.ugc.aweme.poi.player.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayState[] $VALUES;
    public static final PlayState PLAY_STATE_ERROR;
    public static final PlayState PLAY_STATE_PAUSED;
    public static final PlayState PLAY_STATE_PLAYING;
    public static final PlayState PLAY_STATE_STOPPED;
    public static final PlayState PLAY_STATE_UNKNOWN;

    public static EnumEntries<PlayState> getEntries() {
        return $ENTRIES;
    }

    public static PlayState[] values() {
        return (PlayState[]) $VALUES.clone();
    }

    static {
        PlayState playState = new PlayState("PLAY_STATE_UNKNOWN", 0);
        PLAY_STATE_UNKNOWN = playState;
        PlayState playState2 = new PlayState("PLAY_STATE_PLAYING", 1);
        PLAY_STATE_PLAYING = playState2;
        PlayState playState3 = new PlayState("PLAY_STATE_PAUSED", 2);
        PLAY_STATE_PAUSED = playState3;
        PlayState playState4 = new PlayState("PLAY_STATE_STOPPED", 3);
        PLAY_STATE_STOPPED = playState4;
        PlayState playState5 = new PlayState("PLAY_STATE_ERROR", 4);
        PLAY_STATE_ERROR = playState5;
        PlayState[] playStateArr = {playState, playState2, playState3, playState4, playState5};
        $VALUES = playStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playStateArr);
    }

    public static PlayState valueOf(String str) {
        return (PlayState) Enum.valueOf(PlayState.class, str);
    }

    public PlayState(String str, int i) {
    }
}
