package com.ss.android.ugc.aweme.closefriends.audio.wave.player;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class AudioPlayerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioPlayerState[] $VALUES;
    public static final AudioPlayerState STATE_BUFFERING;
    public static final AudioPlayerState STATE_COMPLETED;
    public static final AudioPlayerState STATE_ERROR;
    public static final AudioPlayerState STATE_IDLE;
    public static final AudioPlayerState STATE_PAUSED;
    public static final AudioPlayerState STATE_PLAYING;
    public static final AudioPlayerState STATE_PREPARE;
    public static final AudioPlayerState STATE_RELEASED;
    public static final AudioPlayerState STATE_STOPPED;
    public static final AudioPlayerState STATE_UNKNOWN;
    public final int status;

    public static EnumEntries<AudioPlayerState> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static AudioPlayerState[] values() {
        return (AudioPlayerState[]) $VALUES.clone();
    }

    static {
        AudioPlayerState audioPlayerState = new AudioPlayerState("STATE_ERROR", 0, -1);
        STATE_ERROR = audioPlayerState;
        AudioPlayerState audioPlayerState2 = new AudioPlayerState("STATE_IDLE", 1, 0);
        STATE_IDLE = audioPlayerState2;
        AudioPlayerState audioPlayerState3 = new AudioPlayerState("STATE_PREPARE", 2, 1);
        STATE_PREPARE = audioPlayerState3;
        AudioPlayerState audioPlayerState4 = new AudioPlayerState("STATE_PLAYING", 3, 2);
        STATE_PLAYING = audioPlayerState4;
        AudioPlayerState audioPlayerState5 = new AudioPlayerState("STATE_BUFFERING", 4, 3);
        STATE_BUFFERING = audioPlayerState5;
        AudioPlayerState audioPlayerState6 = new AudioPlayerState("STATE_PAUSED", 5, 4);
        STATE_PAUSED = audioPlayerState6;
        AudioPlayerState audioPlayerState7 = new AudioPlayerState("STATE_STOPPED", 6, 5);
        STATE_STOPPED = audioPlayerState7;
        AudioPlayerState audioPlayerState8 = new AudioPlayerState("STATE_COMPLETED", 7, 6);
        STATE_COMPLETED = audioPlayerState8;
        AudioPlayerState audioPlayerState9 = new AudioPlayerState("STATE_RELEASED", 8, 7);
        STATE_RELEASED = audioPlayerState9;
        AudioPlayerState audioPlayerState10 = new AudioPlayerState("STATE_UNKNOWN", 9, 8);
        STATE_UNKNOWN = audioPlayerState10;
        AudioPlayerState[] audioPlayerStateArr = {audioPlayerState, audioPlayerState2, audioPlayerState3, audioPlayerState4, audioPlayerState5, audioPlayerState6, audioPlayerState7, audioPlayerState8, audioPlayerState9, audioPlayerState10};
        $VALUES = audioPlayerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioPlayerStateArr);
    }

    public static AudioPlayerState valueOf(String str) {
        return (AudioPlayerState) Enum.valueOf(AudioPlayerState.class, str);
    }

    public AudioPlayerState(String str, int i, int i2) {
        this.status = i2;
    }
}
