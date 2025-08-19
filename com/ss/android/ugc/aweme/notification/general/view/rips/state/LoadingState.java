package com.ss.android.ugc.aweme.notification.general.view.rips.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class LoadingState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadingState[] $VALUES;
    public static final LoadingState LOAD_EMPTY;
    public static final LoadingState NET_ERROR;
    public static final LoadingState RESET;
    public static final LoadingState ShowLoadError;
    public static final LoadingState ShowLoadMoreError;
    public static final LoadingState ShowLoadMoreLoading;

    public static EnumEntries<LoadingState> getEntries() {
        return $ENTRIES;
    }

    public static LoadingState[] values() {
        return (LoadingState[]) $VALUES.clone();
    }

    static {
        LoadingState loadingState = new LoadingState("RESET", 0);
        RESET = loadingState;
        LoadingState loadingState2 = new LoadingState("ShowLoadMoreLoading", 1);
        ShowLoadMoreLoading = loadingState2;
        LoadingState loadingState3 = new LoadingState("ShowLoadMoreError", 2);
        ShowLoadMoreError = loadingState3;
        LoadingState loadingState4 = new LoadingState("ShowLoadError", 3);
        ShowLoadError = loadingState4;
        LoadingState loadingState5 = new LoadingState("NET_ERROR", 4);
        NET_ERROR = loadingState5;
        LoadingState loadingState6 = new LoadingState("LOAD_EMPTY", 5);
        LOAD_EMPTY = loadingState6;
        LoadingState[] loadingStateArr = {loadingState, loadingState2, loadingState3, loadingState4, loadingState5, loadingState6};
        $VALUES = loadingStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingStateArr);
    }

    public static LoadingState valueOf(String str) {
        return (LoadingState) Enum.valueOf(LoadingState.class, str);
    }

    public LoadingState(String str, int i) {
    }
}
