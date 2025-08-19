package com.ss.android.ugc.aweme.player.player;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class SeekState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeekState[] $VALUES;
    public static final SeekState SEEKING;
    public static final SeekState SEEK_FAILED;
    public static final SeekState SEEK_SUCCESS;

    public static EnumEntries<SeekState> getEntries() {
        return $ENTRIES;
    }

    public static SeekState[] values() {
        return (SeekState[]) $VALUES.clone();
    }

    static {
        SeekState seekState = new SeekState("SEEKING", 0);
        SEEKING = seekState;
        SeekState seekState2 = new SeekState("SEEK_SUCCESS", 1);
        SEEK_SUCCESS = seekState2;
        SeekState seekState3 = new SeekState("SEEK_FAILED", 2);
        SEEK_FAILED = seekState3;
        SeekState[] seekStateArr = {seekState, seekState2, seekState3};
        $VALUES = seekStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seekStateArr);
    }

    public static SeekState valueOf(String str) {
        return (SeekState) Enum.valueOf(SeekState.class, str);
    }

    public SeekState(String str, int i) {
    }
}
