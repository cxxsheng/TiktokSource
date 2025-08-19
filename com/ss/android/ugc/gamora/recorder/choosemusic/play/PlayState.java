package com.ss.android.ugc.gamora.recorder.choosemusic.play;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class PlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayState[] $VALUES;
    public static final PlayState ERROR;
    public static final PlayState LOADING;
    public static final PlayState PAUSE;
    public static final PlayState PLAY;

    public static EnumEntries<PlayState> getEntries() {
        return $ENTRIES;
    }

    public static PlayState[] values() {
        return (PlayState[]) $VALUES.clone();
    }

    static {
        PlayState playState = new PlayState("ERROR", 0);
        ERROR = playState;
        PlayState playState2 = new PlayState("LOADING", 1);
        LOADING = playState2;
        PlayState playState3 = new PlayState("PLAY", 2);
        PLAY = playState3;
        PlayState playState4 = new PlayState("PAUSE", 3);
        PAUSE = playState4;
        PlayState[] playStateArr = {playState, playState2, playState3, playState4};
        $VALUES = playStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playStateArr);
    }

    public static PlayState valueOf(String str) {
        return (PlayState) Enum.valueOf(PlayState.class, str);
    }

    public PlayState(String str, int i) {
    }
}
