package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class LoadState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadState[] $VALUES;
    public static final LoadState CANCEL;
    public static final LoadState ERROR;
    public static final LoadState FINISH;
    public static final LoadState START;
    public static final LoadState SUCCESS;

    public static EnumEntries<LoadState> getEntries() {
        return $ENTRIES;
    }

    public static LoadState[] values() {
        return (LoadState[]) $VALUES.clone();
    }

    static {
        LoadState loadState = new LoadState("START", 0);
        START = loadState;
        LoadState loadState2 = new LoadState("SUCCESS", 1);
        SUCCESS = loadState2;
        LoadState loadState3 = new LoadState("ERROR", 2);
        ERROR = loadState3;
        LoadState loadState4 = new LoadState("CANCEL", 3);
        CANCEL = loadState4;
        LoadState loadState5 = new LoadState("FINISH", 4);
        FINISH = loadState5;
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
