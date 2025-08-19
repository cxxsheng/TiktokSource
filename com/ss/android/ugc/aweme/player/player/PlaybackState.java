package com.ss.android.ugc.aweme.player.player;

import X.C1216480heV;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class PlaybackState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaybackState[] $VALUES;
    public static final PlaybackState PLAYBACK_STATE_ERROR;
    public static final PlaybackState PLAYBACK_STATE_PAUSED;
    public static final PlaybackState PLAYBACK_STATE_PLAYING;
    public static final PlaybackState PLAYBACK_STATE_START;
    public static final PlaybackState PLAYBACK_STATE_STOPPED;

    public static EnumEntries<PlaybackState> getEntries() {
        return $ENTRIES;
    }

    public static PlaybackState[] values() {
        return (PlaybackState[]) $VALUES.clone();
    }

    public final boolean isPlayingState() {
        int i = C1216480heV.LIZ[ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    static {
        PlaybackState playbackState = new PlaybackState("PLAYBACK_STATE_START", 0);
        PLAYBACK_STATE_START = playbackState;
        PlaybackState playbackState2 = new PlaybackState("PLAYBACK_STATE_PLAYING", 1);
        PLAYBACK_STATE_PLAYING = playbackState2;
        PlaybackState playbackState3 = new PlaybackState("PLAYBACK_STATE_PAUSED", 2);
        PLAYBACK_STATE_PAUSED = playbackState3;
        PlaybackState playbackState4 = new PlaybackState("PLAYBACK_STATE_STOPPED", 3);
        PLAYBACK_STATE_STOPPED = playbackState4;
        PlaybackState playbackState5 = new PlaybackState("PLAYBACK_STATE_ERROR", 4);
        PLAYBACK_STATE_ERROR = playbackState5;
        PlaybackState[] playbackStateArr = {playbackState, playbackState2, playbackState3, playbackState4, playbackState5};
        $VALUES = playbackStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playbackStateArr);
    }

    public static PlaybackState valueOf(String str) {
        return (PlaybackState) Enum.valueOf(PlaybackState.class, str);
    }

    public PlaybackState(String str, int i) {
    }
}
