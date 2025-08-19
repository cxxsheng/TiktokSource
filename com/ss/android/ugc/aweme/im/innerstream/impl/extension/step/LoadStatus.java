package com.ss.android.ugc.aweme.im.innerstream.impl.extension.step;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class LoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadStatus[] $VALUES;
    public static final LoadStatus INIT;
    public static final LoadStatus LOAD_MORE;
    public static final LoadStatus LOAD_OLD;
    public static final LoadStatus REFRESH;

    public static EnumEntries<LoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadStatus[] values() {
        return (LoadStatus[]) $VALUES.clone();
    }

    static {
        LoadStatus loadStatus = new LoadStatus("INIT", 0);
        INIT = loadStatus;
        LoadStatus loadStatus2 = new LoadStatus("LOAD_MORE", 1);
        LOAD_MORE = loadStatus2;
        LoadStatus loadStatus3 = new LoadStatus("LOAD_OLD", 2);
        LOAD_OLD = loadStatus3;
        LoadStatus loadStatus4 = new LoadStatus("REFRESH", 3);
        REFRESH = loadStatus4;
        LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4};
        $VALUES = loadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
    }

    public static LoadStatus valueOf(String str) {
        return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
    }

    public LoadStatus(String str, int i) {
    }
}
