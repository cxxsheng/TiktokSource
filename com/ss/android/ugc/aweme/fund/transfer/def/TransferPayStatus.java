package com.ss.android.ugc.aweme.fund.transfer.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class TransferPayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransferPayStatus[] $VALUES;
    public static final TransferPayStatus PAY_FAIL;
    public static final TransferPayStatus PAY_PROCESSING;
    public static final TransferPayStatus PAY_SUCCESS;
    public final int value;

    public static EnumEntries<TransferPayStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TransferPayStatus[] values() {
        return (TransferPayStatus[]) $VALUES.clone();
    }

    static {
        TransferPayStatus transferPayStatus = new TransferPayStatus("PAY_SUCCESS", 0, 0);
        PAY_SUCCESS = transferPayStatus;
        TransferPayStatus transferPayStatus2 = new TransferPayStatus("PAY_PROCESSING", 1, 1);
        PAY_PROCESSING = transferPayStatus2;
        TransferPayStatus transferPayStatus3 = new TransferPayStatus("PAY_FAIL", 2, 2);
        PAY_FAIL = transferPayStatus3;
        TransferPayStatus[] transferPayStatusArr = {transferPayStatus, transferPayStatus2, transferPayStatus3};
        $VALUES = transferPayStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transferPayStatusArr);
    }

    public static TransferPayStatus valueOf(String str) {
        return (TransferPayStatus) Enum.valueOf(TransferPayStatus.class, str);
    }

    public TransferPayStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
