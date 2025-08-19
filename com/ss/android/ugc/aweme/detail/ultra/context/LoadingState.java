package com.ss.android.ugc.aweme.detail.ultra.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class LoadingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadingState[] $VALUES;
    public static final LoadingState IDLE;
    public static final LoadingState LOADING_LATEST;
    public static final LoadingState LOADING_MORE;
    public static final LoadingState REFRESHING;

    public static EnumEntries<LoadingState> getEntries() {
        return $ENTRIES;
    }

    public static LoadingState[] values() {
        return (LoadingState[]) $VALUES.clone();
    }

    static {
        LoadingState loadingState = new LoadingState("IDLE", 0);
        IDLE = loadingState;
        LoadingState loadingState2 = new LoadingState("REFRESHING", 1);
        REFRESHING = loadingState2;
        LoadingState loadingState3 = new LoadingState("LOADING_MORE", 2);
        LOADING_MORE = loadingState3;
        LoadingState loadingState4 = new LoadingState("LOADING_LATEST", 3);
        LOADING_LATEST = loadingState4;
        LoadingState[] loadingStateArr = {loadingState, loadingState2, loadingState3, loadingState4};
        $VALUES = loadingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingStateArr);
    }

    public static LoadingState valueOf(String str) {
        return (LoadingState) Enum.valueOf(LoadingState.class, str);
    }

    public LoadingState(String str, int i) {
    }
}
