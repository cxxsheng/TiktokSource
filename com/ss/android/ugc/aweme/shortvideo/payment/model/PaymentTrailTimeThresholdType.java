package com.ss.android.ugc.aweme.shortvideo.payment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PaymentTrailTimeThresholdType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaymentTrailTimeThresholdType[] $VALUES;
    public static final PaymentTrailTimeThresholdType ABSOULTE;
    public static final PaymentTrailTimeThresholdType PRECENT;
    public final int type;

    public static EnumEntries<PaymentTrailTimeThresholdType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PaymentTrailTimeThresholdType[] values() {
        return (PaymentTrailTimeThresholdType[]) $VALUES.clone();
    }

    static {
        PaymentTrailTimeThresholdType paymentTrailTimeThresholdType = new PaymentTrailTimeThresholdType("ABSOULTE", 0, 1);
        ABSOULTE = paymentTrailTimeThresholdType;
        PaymentTrailTimeThresholdType paymentTrailTimeThresholdType2 = new PaymentTrailTimeThresholdType("PRECENT", 1, 2);
        PRECENT = paymentTrailTimeThresholdType2;
        PaymentTrailTimeThresholdType[] paymentTrailTimeThresholdTypeArr = {paymentTrailTimeThresholdType, paymentTrailTimeThresholdType2};
        $VALUES = paymentTrailTimeThresholdTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentTrailTimeThresholdTypeArr);
    }

    public static PaymentTrailTimeThresholdType valueOf(String str) {
        return (PaymentTrailTimeThresholdType) Enum.valueOf(PaymentTrailTimeThresholdType.class, str);
    }

    public PaymentTrailTimeThresholdType(String str, int i, int i2) {
        this.type = i2;
    }
}
