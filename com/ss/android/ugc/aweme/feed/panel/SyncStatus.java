package com.ss.android.ugc.aweme.feed.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SyncStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SyncStatus[] $VALUES;
    public static final SyncStatus NONE;
    public static final SyncStatus ORDER_SAME;
    public static final SyncStatus SAME;
    public static final SyncStatus SIZE_SAME;

    public static EnumEntries<SyncStatus> getEntries() {
        return $ENTRIES;
    }

    public static SyncStatus[] values() {
        return (SyncStatus[]) $VALUES.clone();
    }

    static {
        SyncStatus syncStatus = new SyncStatus("NONE", 0);
        NONE = syncStatus;
        SyncStatus syncStatus2 = new SyncStatus("ORDER_SAME", 1);
        ORDER_SAME = syncStatus2;
        SyncStatus syncStatus3 = new SyncStatus("SIZE_SAME", 2);
        SIZE_SAME = syncStatus3;
        SyncStatus syncStatus4 = new SyncStatus("SAME", 3);
        SAME = syncStatus4;
        SyncStatus[] syncStatusArr = {syncStatus, syncStatus2, syncStatus3, syncStatus4};
        $VALUES = syncStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(syncStatusArr);
    }

    public static SyncStatus valueOf(String str) {
        return (SyncStatus) Enum.valueOf(SyncStatus.class, str);
    }

    public SyncStatus(String str, int i) {
    }
}
