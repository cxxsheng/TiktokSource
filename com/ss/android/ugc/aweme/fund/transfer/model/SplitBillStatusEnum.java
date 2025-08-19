package com.ss.android.ugc.aweme.fund.transfer.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class SplitBillStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SplitBillStatusEnum[] $VALUES;
    public static final SplitBillStatusEnum CLOSED;
    public static final SplitBillStatusEnum NONE;
    public static final SplitBillStatusEnum PROCESSING;
    public static final SplitBillStatusEnum SUCCESS;
    public final int value;

    public static EnumEntries<SplitBillStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SplitBillStatusEnum[] values() {
        return (SplitBillStatusEnum[]) $VALUES.clone();
    }

    static {
        SplitBillStatusEnum splitBillStatusEnum = new SplitBillStatusEnum("PROCESSING", 0, 0);
        PROCESSING = splitBillStatusEnum;
        SplitBillStatusEnum splitBillStatusEnum2 = new SplitBillStatusEnum("SUCCESS", 1, 1);
        SUCCESS = splitBillStatusEnum2;
        SplitBillStatusEnum splitBillStatusEnum3 = new SplitBillStatusEnum("CLOSED", 2, 2);
        CLOSED = splitBillStatusEnum3;
        SplitBillStatusEnum splitBillStatusEnum4 = new SplitBillStatusEnum("NONE", 3, 3);
        NONE = splitBillStatusEnum4;
        SplitBillStatusEnum[] splitBillStatusEnumArr = {splitBillStatusEnum, splitBillStatusEnum2, splitBillStatusEnum3, splitBillStatusEnum4};
        $VALUES = splitBillStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(splitBillStatusEnumArr);
    }

    public static SplitBillStatusEnum valueOf(String str) {
        return (SplitBillStatusEnum) Enum.valueOf(SplitBillStatusEnum.class, str);
    }

    public SplitBillStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
