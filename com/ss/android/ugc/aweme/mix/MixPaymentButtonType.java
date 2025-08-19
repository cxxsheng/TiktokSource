package com.ss.android.ugc.aweme.mix;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MixPaymentButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MixPaymentButtonType[] $VALUES;
    public static final MixPaymentButtonType BUY_ALL;
    public static final MixPaymentButtonType BUY_MANY;
    public static final MixPaymentButtonType BUY_ONE;
    public final int value;

    public static EnumEntries<MixPaymentButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MixPaymentButtonType[] values() {
        return (MixPaymentButtonType[]) $VALUES.clone();
    }

    static {
        MixPaymentButtonType mixPaymentButtonType = new MixPaymentButtonType("BUY_ALL", 0, 1);
        BUY_ALL = mixPaymentButtonType;
        MixPaymentButtonType mixPaymentButtonType2 = new MixPaymentButtonType("BUY_ONE", 1, 2);
        BUY_ONE = mixPaymentButtonType2;
        MixPaymentButtonType mixPaymentButtonType3 = new MixPaymentButtonType("BUY_MANY", 2, 3);
        BUY_MANY = mixPaymentButtonType3;
        MixPaymentButtonType[] mixPaymentButtonTypeArr = {mixPaymentButtonType, mixPaymentButtonType2, mixPaymentButtonType3};
        $VALUES = mixPaymentButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mixPaymentButtonTypeArr);
    }

    public static MixPaymentButtonType valueOf(String str) {
        return (MixPaymentButtonType) Enum.valueOf(MixPaymentButtonType.class, str);
    }

    public MixPaymentButtonType(String str, int i, int i2) {
        this.value = i2;
    }
}
