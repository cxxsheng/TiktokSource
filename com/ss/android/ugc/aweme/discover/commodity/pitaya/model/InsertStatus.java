package com.ss.android.ugc.aweme.discover.commodity.pitaya.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InsertStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InsertStatus[] $VALUES;
    public static final InsertStatus INSERTED;
    public static final InsertStatus INSERTING;
    public static final InsertStatus UNKNOWN;

    public static EnumEntries<InsertStatus> getEntries() {
        return $ENTRIES;
    }

    public static InsertStatus[] values() {
        return (InsertStatus[]) $VALUES.clone();
    }

    static {
        InsertStatus insertStatus = new InsertStatus("UNKNOWN", 0);
        UNKNOWN = insertStatus;
        InsertStatus insertStatus2 = new InsertStatus("INSERTING", 1);
        INSERTING = insertStatus2;
        InsertStatus insertStatus3 = new InsertStatus("INSERTED", 2);
        INSERTED = insertStatus3;
        InsertStatus[] insertStatusArr = {insertStatus, insertStatus2, insertStatus3};
        $VALUES = insertStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(insertStatusArr);
    }

    public static InsertStatus valueOf(String str) {
        return (InsertStatus) Enum.valueOf(InsertStatus.class, str);
    }

    public InsertStatus(String str, int i) {
    }
}
