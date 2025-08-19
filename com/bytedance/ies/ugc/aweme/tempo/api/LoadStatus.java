package com.bytedance.ies.ugc.aweme.tempo.api;

import X.C1868940ycr;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class LoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadStatus[] $VALUES;
    public static final C1868940ycr Companion;
    public static final LoadStatus INIT;
    public static final LoadStatus LOADED_FAIL;
    public static final LoadStatus LOADED_SUCCESS;
    public static final LoadStatus LOADING;
    public static final LoadStatus UNKNOWN;

    public static EnumEntries<LoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadStatus[] values() {
        return (LoadStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ycr] */
    static {
        LoadStatus loadStatus = new LoadStatus("UNKNOWN", 0);
        UNKNOWN = loadStatus;
        LoadStatus loadStatus2 = new LoadStatus("INIT", 1);
        INIT = loadStatus2;
        LoadStatus loadStatus3 = new LoadStatus("LOADING", 2);
        LOADING = loadStatus3;
        LoadStatus loadStatus4 = new LoadStatus("LOADED_FAIL", 3);
        LOADED_FAIL = loadStatus4;
        LoadStatus loadStatus5 = new LoadStatus("LOADED_SUCCESS", 4);
        LOADED_SUCCESS = loadStatus5;
        LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4, loadStatus5};
        $VALUES = loadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
        Companion = new Object() { // from class: X.0ycr
        };
    }

    public static LoadStatus valueOf(String str) {
        return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
    }

    public LoadStatus(String str, int i) {
    }
}
