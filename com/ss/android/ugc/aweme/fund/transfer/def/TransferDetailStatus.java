package com.ss.android.ugc.aweme.fund.transfer.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class TransferDetailStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransferDetailStatus[] $VALUES;
    public static final TransferDetailStatus STATUS_FAIL;
    public static final TransferDetailStatus STATUS_NEW;
    public static final TransferDetailStatus STATUS_OVERDUE;
    public static final TransferDetailStatus STATUS_PAYING;
    public static final TransferDetailStatus STATUS_REFUSED;
    public static final TransferDetailStatus STATUS_SUCCESS;
    public static final TransferDetailStatus STATUS_UNKNOWN;
    public final int value;

    public static EnumEntries<TransferDetailStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TransferDetailStatus[] values() {
        return (TransferDetailStatus[]) $VALUES.clone();
    }

    static {
        TransferDetailStatus transferDetailStatus = new TransferDetailStatus("STATUS_PAYING", 0, 0);
        STATUS_PAYING = transferDetailStatus;
        TransferDetailStatus transferDetailStatus2 = new TransferDetailStatus("STATUS_FAIL", 1, 1);
        STATUS_FAIL = transferDetailStatus2;
        TransferDetailStatus transferDetailStatus3 = new TransferDetailStatus("STATUS_NEW", 2, 2);
        STATUS_NEW = transferDetailStatus3;
        TransferDetailStatus transferDetailStatus4 = new TransferDetailStatus("STATUS_SUCCESS", 3, 3);
        STATUS_SUCCESS = transferDetailStatus4;
        TransferDetailStatus transferDetailStatus5 = new TransferDetailStatus("STATUS_REFUSED", 4, 4);
        STATUS_REFUSED = transferDetailStatus5;
        TransferDetailStatus transferDetailStatus6 = new TransferDetailStatus("STATUS_OVERDUE", 5, 5);
        STATUS_OVERDUE = transferDetailStatus6;
        TransferDetailStatus transferDetailStatus7 = new TransferDetailStatus("STATUS_UNKNOWN", 6, 6);
        STATUS_UNKNOWN = transferDetailStatus7;
        TransferDetailStatus[] transferDetailStatusArr = {transferDetailStatus, transferDetailStatus2, transferDetailStatus3, transferDetailStatus4, transferDetailStatus5, transferDetailStatus6, transferDetailStatus7};
        $VALUES = transferDetailStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transferDetailStatusArr);
    }

    public static TransferDetailStatus valueOf(String str) {
        return (TransferDetailStatus) Enum.valueOf(TransferDetailStatus.class, str);
    }

    public TransferDetailStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
