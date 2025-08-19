package com.bytedance.ies.ugc.aweme.classroom.player.info.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class EPPlayerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EPPlayerState[] $VALUES;
    public static final EPPlayerState STATE_BUFFERING;
    public static final EPPlayerState STATE_COMPLETED;
    public static final EPPlayerState STATE_ERROR;
    public static final EPPlayerState STATE_IDLE;
    public static final EPPlayerState STATE_PAUSED;
    public static final EPPlayerState STATE_PLAYING;
    public static final EPPlayerState STATE_PREPARE;
    public static final EPPlayerState STATE_RELEASED;
    public static final EPPlayerState STATE_STOPPED;
    public final int status;

    public static EnumEntries<EPPlayerState> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static EPPlayerState[] values() {
        return (EPPlayerState[]) $VALUES.clone();
    }

    static {
        EPPlayerState ePPlayerState = new EPPlayerState("STATE_ERROR", 0, -1);
        STATE_ERROR = ePPlayerState;
        EPPlayerState ePPlayerState2 = new EPPlayerState("STATE_IDLE", 1, 0);
        STATE_IDLE = ePPlayerState2;
        EPPlayerState ePPlayerState3 = new EPPlayerState("STATE_PREPARE", 2, 1);
        STATE_PREPARE = ePPlayerState3;
        EPPlayerState ePPlayerState4 = new EPPlayerState("STATE_PLAYING", 3, 2);
        STATE_PLAYING = ePPlayerState4;
        EPPlayerState ePPlayerState5 = new EPPlayerState("STATE_BUFFERING", 4, 3);
        STATE_BUFFERING = ePPlayerState5;
        EPPlayerState ePPlayerState6 = new EPPlayerState("STATE_PAUSED", 5, 4);
        STATE_PAUSED = ePPlayerState6;
        EPPlayerState ePPlayerState7 = new EPPlayerState("STATE_STOPPED", 6, 5);
        STATE_STOPPED = ePPlayerState7;
        EPPlayerState ePPlayerState8 = new EPPlayerState("STATE_COMPLETED", 7, 6);
        STATE_COMPLETED = ePPlayerState8;
        EPPlayerState ePPlayerState9 = new EPPlayerState("STATE_RELEASED", 8, 7);
        STATE_RELEASED = ePPlayerState9;
        EPPlayerState[] ePPlayerStateArr = {ePPlayerState, ePPlayerState2, ePPlayerState3, ePPlayerState4, ePPlayerState5, ePPlayerState6, ePPlayerState7, ePPlayerState8, ePPlayerState9};
        $VALUES = ePPlayerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ePPlayerStateArr);
    }

    public static EPPlayerState valueOf(String str) {
        return (EPPlayerState) Enum.valueOf(EPPlayerState.class, str);
    }

    public EPPlayerState(String str, int i, int i2) {
        this.status = i2;
    }
}
