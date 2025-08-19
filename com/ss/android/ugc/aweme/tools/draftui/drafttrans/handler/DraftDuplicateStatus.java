package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class DraftDuplicateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftDuplicateStatus[] $VALUES;
    public static final DraftDuplicateStatus ALL;
    public static final DraftDuplicateStatus NO;
    public static final DraftDuplicateStatus PART;

    public static EnumEntries<DraftDuplicateStatus> getEntries() {
        return $ENTRIES;
    }

    public static DraftDuplicateStatus[] values() {
        return (DraftDuplicateStatus[]) $VALUES.clone();
    }

    static {
        DraftDuplicateStatus draftDuplicateStatus = new DraftDuplicateStatus("NO", 0);
        NO = draftDuplicateStatus;
        DraftDuplicateStatus draftDuplicateStatus2 = new DraftDuplicateStatus("PART", 1);
        PART = draftDuplicateStatus2;
        DraftDuplicateStatus draftDuplicateStatus3 = new DraftDuplicateStatus("ALL", 2);
        ALL = draftDuplicateStatus3;
        DraftDuplicateStatus[] draftDuplicateStatusArr = {draftDuplicateStatus, draftDuplicateStatus2, draftDuplicateStatus3};
        $VALUES = draftDuplicateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftDuplicateStatusArr);
    }

    public static DraftDuplicateStatus valueOf(String str) {
        return (DraftDuplicateStatus) Enum.valueOf(DraftDuplicateStatus.class, str);
    }

    public DraftDuplicateStatus(String str, int i) {
    }
}
