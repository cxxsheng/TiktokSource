package com.bytedance.android.shopping.anchorv3.comment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadState[] $VALUES;
    public static final LoadState FAIL;
    public static final LoadState LOADED;
    public static final LoadState LOADING;
    public static final LoadState RESET;

    public static EnumEntries<LoadState> getEntries() {
        return $ENTRIES;
    }

    public static LoadState[] values() {
        return (LoadState[]) $VALUES.clone();
    }

    static {
        LoadState loadState = new LoadState("RESET", 0);
        RESET = loadState;
        LoadState loadState2 = new LoadState("LOADING", 1);
        LOADING = loadState2;
        LoadState loadState3 = new LoadState("LOADED", 2);
        LOADED = loadState3;
        LoadState loadState4 = new LoadState("FAIL", 3);
        FAIL = loadState4;
        LoadState[] loadStateArr = {loadState, loadState2, loadState3, loadState4};
        $VALUES = loadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
    }

    public static LoadState valueOf(String str) {
        return (LoadState) Enum.valueOf(LoadState.class, str);
    }

    public LoadState(String str, int i) {
    }
}
