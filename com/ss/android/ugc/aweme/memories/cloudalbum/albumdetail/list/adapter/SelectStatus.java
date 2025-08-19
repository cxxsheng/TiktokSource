package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class SelectStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectStatus[] $VALUES;
    public static final SelectStatus NORMAL;
    public static final SelectStatus SELECT;

    public static EnumEntries<SelectStatus> getEntries() {
        return $ENTRIES;
    }

    public static SelectStatus[] values() {
        return (SelectStatus[]) $VALUES.clone();
    }

    static {
        SelectStatus selectStatus = new SelectStatus("NORMAL", 0);
        NORMAL = selectStatus;
        SelectStatus selectStatus2 = new SelectStatus("SELECT", 1);
        SELECT = selectStatus2;
        SelectStatus[] selectStatusArr = {selectStatus, selectStatus2};
        $VALUES = selectStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectStatusArr);
    }

    public static SelectStatus valueOf(String str) {
        return (SelectStatus) Enum.valueOf(SelectStatus.class, str);
    }

    public SelectStatus(String str, int i) {
    }
}
