package com.ss.android.ugc.aweme.o.oplayer.client.player;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class DPlayerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DPlayerState[] $VALUES;
    public static final DPlayerState STATE_BUFFERING;
    public static final DPlayerState STATE_COMPLETED;
    public static final DPlayerState STATE_ERROR;
    public static final DPlayerState STATE_IDLE;
    public static final DPlayerState STATE_PAUSED;
    public static final DPlayerState STATE_PLAYING;
    public static final DPlayerState STATE_PREPARE;
    public static final DPlayerState STATE_RELEASED;
    public static final DPlayerState STATE_STOPPED;
    public final int status;

    public static EnumEntries<DPlayerState> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static DPlayerState[] values() {
        return (DPlayerState[]) $VALUES.clone();
    }

    static {
        DPlayerState dPlayerState = new DPlayerState("STATE_ERROR", 0, -1);
        STATE_ERROR = dPlayerState;
        DPlayerState dPlayerState2 = new DPlayerState("STATE_IDLE", 1, 0);
        STATE_IDLE = dPlayerState2;
        DPlayerState dPlayerState3 = new DPlayerState("STATE_PREPARE", 2, 1);
        STATE_PREPARE = dPlayerState3;
        DPlayerState dPlayerState4 = new DPlayerState("STATE_PLAYING", 3, 2);
        STATE_PLAYING = dPlayerState4;
        DPlayerState dPlayerState5 = new DPlayerState("STATE_BUFFERING", 4, 3);
        STATE_BUFFERING = dPlayerState5;
        DPlayerState dPlayerState6 = new DPlayerState("STATE_PAUSED", 5, 4);
        STATE_PAUSED = dPlayerState6;
        DPlayerState dPlayerState7 = new DPlayerState("STATE_STOPPED", 6, 5);
        STATE_STOPPED = dPlayerState7;
        DPlayerState dPlayerState8 = new DPlayerState("STATE_COMPLETED", 7, 6);
        STATE_COMPLETED = dPlayerState8;
        DPlayerState dPlayerState9 = new DPlayerState("STATE_RELEASED", 8, 7);
        STATE_RELEASED = dPlayerState9;
        DPlayerState[] dPlayerStateArr = {dPlayerState, dPlayerState2, dPlayerState3, dPlayerState4, dPlayerState5, dPlayerState6, dPlayerState7, dPlayerState8, dPlayerState9};
        $VALUES = dPlayerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dPlayerStateArr);
    }

    public static DPlayerState valueOf(String str) {
        return (DPlayerState) Enum.valueOf(DPlayerState.class, str);
    }

    public DPlayerState(String str, int i, int i2) {
        this.status = i2;
    }
}
