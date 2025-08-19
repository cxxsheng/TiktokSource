package com.ss.android.ugc.aweme.tools.draftui.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DraftLegalStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftLegalStatus[] $VALUES;
    public static final DraftLegalStatus INTACT;
    public static final DraftLegalStatus NOT_AVAILABLE;
    public static final DraftLegalStatus PART_DAMAGED;
    public static final DraftLegalStatus PART_DCIM_DELETED;

    public static EnumEntries<DraftLegalStatus> getEntries() {
        return $ENTRIES;
    }

    public static DraftLegalStatus[] values() {
        return (DraftLegalStatus[]) $VALUES.clone();
    }

    static {
        DraftLegalStatus draftLegalStatus = new DraftLegalStatus("INTACT", 0);
        INTACT = draftLegalStatus;
        DraftLegalStatus draftLegalStatus2 = new DraftLegalStatus("PART_DCIM_DELETED", 1);
        PART_DCIM_DELETED = draftLegalStatus2;
        DraftLegalStatus draftLegalStatus3 = new DraftLegalStatus("PART_DAMAGED", 2);
        PART_DAMAGED = draftLegalStatus3;
        DraftLegalStatus draftLegalStatus4 = new DraftLegalStatus("NOT_AVAILABLE", 3);
        NOT_AVAILABLE = draftLegalStatus4;
        DraftLegalStatus[] draftLegalStatusArr = {draftLegalStatus, draftLegalStatus2, draftLegalStatus3, draftLegalStatus4};
        $VALUES = draftLegalStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftLegalStatusArr);
    }

    public static DraftLegalStatus valueOf(String str) {
        return (DraftLegalStatus) Enum.valueOf(DraftLegalStatus.class, str);
    }

    public DraftLegalStatus(String str, int i) {
    }
}
