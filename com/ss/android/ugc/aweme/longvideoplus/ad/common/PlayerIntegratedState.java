package com.ss.android.ugc.aweme.longvideoplus.ad.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayerIntegratedState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayerIntegratedState[] $VALUES;
    public static final PlayerIntegratedState HAS_INTEGRATED_AD_PLAYING;
    public static final PlayerIntegratedState INTEGRATED;
    public static final PlayerIntegratedState NOT_INTEGRATED;

    public static EnumEntries<PlayerIntegratedState> getEntries() {
        return $ENTRIES;
    }

    public static PlayerIntegratedState[] values() {
        return (PlayerIntegratedState[]) $VALUES.clone();
    }

    static {
        PlayerIntegratedState playerIntegratedState = new PlayerIntegratedState("NOT_INTEGRATED", 0);
        NOT_INTEGRATED = playerIntegratedState;
        PlayerIntegratedState playerIntegratedState2 = new PlayerIntegratedState("INTEGRATED", 1);
        INTEGRATED = playerIntegratedState2;
        PlayerIntegratedState playerIntegratedState3 = new PlayerIntegratedState("HAS_INTEGRATED_AD_PLAYING", 2);
        HAS_INTEGRATED_AD_PLAYING = playerIntegratedState3;
        PlayerIntegratedState[] playerIntegratedStateArr = {playerIntegratedState, playerIntegratedState2, playerIntegratedState3};
        $VALUES = playerIntegratedStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playerIntegratedStateArr);
    }

    public static PlayerIntegratedState valueOf(String str) {
        return (PlayerIntegratedState) Enum.valueOf(PlayerIntegratedState.class, str);
    }

    public PlayerIntegratedState(String str, int i) {
    }
}
