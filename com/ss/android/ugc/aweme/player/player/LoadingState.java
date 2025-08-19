package com.ss.android.ugc.aweme.player.player;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class LoadingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadingState[] $VALUES;
    public static final LoadingState LOAD_STATE_ERROR;
    public static final LoadingState LOAD_STATE_PLAYABLE;
    public static final LoadingState LOAD_STATE_STALLED;

    public static EnumEntries<LoadingState> getEntries() {
        return $ENTRIES;
    }

    public static LoadingState[] values() {
        return (LoadingState[]) $VALUES.clone();
    }

    static {
        LoadingState loadingState = new LoadingState("LOAD_STATE_PLAYABLE", 0);
        LOAD_STATE_PLAYABLE = loadingState;
        LoadingState loadingState2 = new LoadingState("LOAD_STATE_STALLED", 1);
        LOAD_STATE_STALLED = loadingState2;
        LoadingState loadingState3 = new LoadingState("LOAD_STATE_ERROR", 2);
        LOAD_STATE_ERROR = loadingState3;
        LoadingState[] loadingStateArr = {loadingState, loadingState2, loadingState3};
        $VALUES = loadingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingStateArr);
    }

    public static LoadingState valueOf(String str) {
        return (LoadingState) Enum.valueOf(LoadingState.class, str);
    }

    public LoadingState(String str, int i) {
    }
}
