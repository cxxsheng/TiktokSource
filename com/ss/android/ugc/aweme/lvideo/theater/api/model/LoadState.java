package com.ss.android.ugc.aweme.lvideo.theater.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LoadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadState[] $VALUES;
    public static final LoadState Empty;
    public static final LoadState Error;
    public static final LoadState Loading;
    public static final LoadState Normal;
    public static final LoadState Refreshing;

    public static EnumEntries<LoadState> getEntries() {
        return $ENTRIES;
    }

    public static LoadState[] values() {
        return (LoadState[]) $VALUES.clone();
    }

    static {
        LoadState loadState = new LoadState("Refreshing", 0);
        Refreshing = loadState;
        LoadState loadState2 = new LoadState("Loading", 1);
        Loading = loadState2;
        LoadState loadState3 = new LoadState("Error", 2);
        Error = loadState3;
        LoadState loadState4 = new LoadState("Empty", 3);
        Empty = loadState4;
        LoadState loadState5 = new LoadState("Normal", 4);
        Normal = loadState5;
        LoadState[] loadStateArr = {loadState, loadState2, loadState3, loadState4, loadState5};
        $VALUES = loadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
    }

    public static LoadState valueOf(String str) {
        return (LoadState) Enum.valueOf(LoadState.class, str);
    }

    public LoadState(String str, int i) {
    }
}
