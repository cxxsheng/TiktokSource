package com.ss.android.ugc.aweme.payment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class MixNewPaymentStatusType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MixNewPaymentStatusType[] $VALUES;
    public static final MixNewPaymentStatusType FREE_MIX_HAS_PAYMENT_VIDEO;
    public static final MixNewPaymentStatusType NONE;
    public static final MixNewPaymentStatusType PAYMENT_MIX;
    public static final MixNewPaymentStatusType PAYMENT_MIX_WITHOUT_PAY;
    public final int value;

    public static EnumEntries<MixNewPaymentStatusType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MixNewPaymentStatusType[] values() {
        return (MixNewPaymentStatusType[]) $VALUES.clone();
    }

    static {
        MixNewPaymentStatusType mixNewPaymentStatusType = new MixNewPaymentStatusType("NONE", 0, 0);
        NONE = mixNewPaymentStatusType;
        MixNewPaymentStatusType mixNewPaymentStatusType2 = new MixNewPaymentStatusType("PAYMENT_MIX", 1, 1);
        PAYMENT_MIX = mixNewPaymentStatusType2;
        MixNewPaymentStatusType mixNewPaymentStatusType3 = new MixNewPaymentStatusType("FREE_MIX_HAS_PAYMENT_VIDEO", 2, 2);
        FREE_MIX_HAS_PAYMENT_VIDEO = mixNewPaymentStatusType3;
        MixNewPaymentStatusType mixNewPaymentStatusType4 = new MixNewPaymentStatusType("PAYMENT_MIX_WITHOUT_PAY", 3, 3);
        PAYMENT_MIX_WITHOUT_PAY = mixNewPaymentStatusType4;
        MixNewPaymentStatusType[] mixNewPaymentStatusTypeArr = {mixNewPaymentStatusType, mixNewPaymentStatusType2, mixNewPaymentStatusType3, mixNewPaymentStatusType4};
        $VALUES = mixNewPaymentStatusTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mixNewPaymentStatusTypeArr);
    }

    public static MixNewPaymentStatusType valueOf(String str) {
        return (MixNewPaymentStatusType) Enum.valueOf(MixNewPaymentStatusType.class, str);
    }

    public MixNewPaymentStatusType(String str, int i, int i2) {
        this.value = i2;
    }
}
