package com.ss.android.ugc.aweme.fund.transfer.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TransferActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransferActionType[] $VALUES;
    public static final TransferActionType RECEIVE;
    public static final TransferActionType REFUND;
    public final int value;

    public static EnumEntries<TransferActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TransferActionType[] values() {
        return (TransferActionType[]) $VALUES.clone();
    }

    static {
        TransferActionType transferActionType = new TransferActionType("RECEIVE", 0, 1);
        RECEIVE = transferActionType;
        TransferActionType transferActionType2 = new TransferActionType("REFUND", 1, 2);
        REFUND = transferActionType2;
        TransferActionType[] transferActionTypeArr = {transferActionType, transferActionType2};
        $VALUES = transferActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transferActionTypeArr);
    }

    public static TransferActionType valueOf(String str) {
        return (TransferActionType) Enum.valueOf(TransferActionType.class, str);
    }

    public TransferActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
