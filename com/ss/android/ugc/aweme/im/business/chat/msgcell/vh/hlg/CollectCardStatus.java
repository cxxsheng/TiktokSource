package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.hlg;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CollectCardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectCardStatus[] $VALUES;
    public static final CollectCardStatus DONE;
    public static final CollectCardStatus INVALID;
    public static final CollectCardStatus MISSED;
    public static final CollectCardStatus VALID;
    public final int value;

    public static EnumEntries<CollectCardStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CollectCardStatus[] values() {
        return (CollectCardStatus[]) $VALUES.clone();
    }

    static {
        CollectCardStatus collectCardStatus = new CollectCardStatus("VALID", 0, 0);
        VALID = collectCardStatus;
        CollectCardStatus collectCardStatus2 = new CollectCardStatus("DONE", 1, 1);
        DONE = collectCardStatus2;
        CollectCardStatus collectCardStatus3 = new CollectCardStatus("MISSED", 2, 2);
        MISSED = collectCardStatus3;
        CollectCardStatus collectCardStatus4 = new CollectCardStatus("INVALID", 3, 3);
        INVALID = collectCardStatus4;
        CollectCardStatus[] collectCardStatusArr = {collectCardStatus, collectCardStatus2, collectCardStatus3, collectCardStatus4};
        $VALUES = collectCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectCardStatusArr);
    }

    public static CollectCardStatus valueOf(String str) {
        return (CollectCardStatus) Enum.valueOf(CollectCardStatus.class, str);
    }

    public CollectCardStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
