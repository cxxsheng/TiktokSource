package com.bytedance.ies.ugc.aweme.classroom.outline;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class LoadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadState[] $VALUES;
    public static final LoadState Error;
    public static final LoadState Loading;
    public static final LoadState Success;

    public static EnumEntries<LoadState> getEntries() {
        return $ENTRIES;
    }

    public static LoadState[] values() {
        return (LoadState[]) $VALUES.clone();
    }

    static {
        LoadState loadState = new LoadState("Loading", 0);
        Loading = loadState;
        LoadState loadState2 = new LoadState("Error", 1);
        Error = loadState2;
        LoadState loadState3 = new LoadState("Success", 2);
        Success = loadState3;
        LoadState[] loadStateArr = {loadState, loadState2, loadState3};
        $VALUES = loadStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
    }

    public static LoadState valueOf(String str) {
        return (LoadState) Enum.valueOf(LoadState.class, str);
    }

    public LoadState(String str, int i) {
    }
}
