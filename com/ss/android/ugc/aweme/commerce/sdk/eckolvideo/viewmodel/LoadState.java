package com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadState[] $VALUES;
    public static final LoadState DEFAULT;
    public static final LoadState FAILED;
    public static final LoadState LOADED;
    public static final LoadState LOADING;

    public static EnumEntries<LoadState> getEntries() {
        return $ENTRIES;
    }

    public static LoadState[] values() {
        return (LoadState[]) $VALUES.clone();
    }

    static {
        LoadState loadState = new LoadState("LOADING", 0);
        LOADING = loadState;
        LoadState loadState2 = new LoadState("FAILED", 1);
        FAILED = loadState2;
        LoadState loadState3 = new LoadState("LOADED", 2);
        LOADED = loadState3;
        LoadState loadState4 = new LoadState("DEFAULT", 3);
        DEFAULT = loadState4;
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
