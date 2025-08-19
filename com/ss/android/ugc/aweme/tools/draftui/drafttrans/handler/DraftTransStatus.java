package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class DraftTransStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftTransStatus[] $VALUES;
    public static final DraftTransStatus FAILED;
    public static final DraftTransStatus IDLE;
    public static final DraftTransStatus NOT_SUPPORT;
    public static final DraftTransStatus RUNNING;
    public static final DraftTransStatus SUCCESS;

    public static EnumEntries<DraftTransStatus> getEntries() {
        return $ENTRIES;
    }

    public static DraftTransStatus[] values() {
        return (DraftTransStatus[]) $VALUES.clone();
    }

    public final boolean isCompleted() {
        if (this != SUCCESS && this != FAILED && this != NOT_SUPPORT) {
            return false;
        }
        return true;
    }

    static {
        DraftTransStatus draftTransStatus = new DraftTransStatus("IDLE", 0);
        IDLE = draftTransStatus;
        DraftTransStatus draftTransStatus2 = new DraftTransStatus("RUNNING", 1);
        RUNNING = draftTransStatus2;
        DraftTransStatus draftTransStatus3 = new DraftTransStatus("SUCCESS", 2);
        SUCCESS = draftTransStatus3;
        DraftTransStatus draftTransStatus4 = new DraftTransStatus("FAILED", 3);
        FAILED = draftTransStatus4;
        DraftTransStatus draftTransStatus5 = new DraftTransStatus("NOT_SUPPORT", 4);
        NOT_SUPPORT = draftTransStatus5;
        DraftTransStatus[] draftTransStatusArr = {draftTransStatus, draftTransStatus2, draftTransStatus3, draftTransStatus4, draftTransStatus5};
        $VALUES = draftTransStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftTransStatusArr);
    }

    public static DraftTransStatus valueOf(String str) {
        return (DraftTransStatus) Enum.valueOf(DraftTransStatus.class, str);
    }

    public DraftTransStatus(String str, int i) {
    }
}
