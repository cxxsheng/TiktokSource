package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.simvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PlayerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerState[] $VALUES;
    public static final PlayerState NEED_RELEASE;
    public static final PlayerState RELEASE;
    public static final PlayerState STOPPED;

    public static EnumEntries<PlayerState> getEntries() {
        return $ENTRIES;
    }

    public static PlayerState[] values() {
        return (PlayerState[]) $VALUES.clone();
    }

    static {
        PlayerState playerState = new PlayerState("STOPPED", 0);
        STOPPED = playerState;
        PlayerState playerState2 = new PlayerState("NEED_RELEASE", 1);
        NEED_RELEASE = playerState2;
        PlayerState playerState3 = new PlayerState("RELEASE", 2);
        RELEASE = playerState3;
        PlayerState[] playerStateArr = {playerState, playerState2, playerState3};
        $VALUES = playerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerStateArr);
    }

    public static PlayerState valueOf(String str) {
        return (PlayerState) Enum.valueOf(PlayerState.class, str);
    }

    public PlayerState(String str, int i) {
    }
}
