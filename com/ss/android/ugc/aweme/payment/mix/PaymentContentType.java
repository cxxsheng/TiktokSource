package com.ss.android.ugc.aweme.payment.mix;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PaymentContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaymentContentType[] $VALUES;
    public static final PaymentContentType MIX;
    public static final PaymentContentType SERIES;
    public final int value;

    public static EnumEntries<PaymentContentType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PaymentContentType[] values() {
        return (PaymentContentType[]) $VALUES.clone();
    }

    static {
        PaymentContentType paymentContentType = new PaymentContentType("MIX", 0, 1);
        MIX = paymentContentType;
        PaymentContentType paymentContentType2 = new PaymentContentType("SERIES", 1, 2);
        SERIES = paymentContentType2;
        PaymentContentType[] paymentContentTypeArr = {paymentContentType, paymentContentType2};
        $VALUES = paymentContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentContentTypeArr);
    }

    public static PaymentContentType valueOf(String str) {
        return (PaymentContentType) Enum.valueOf(PaymentContentType.class, str);
    }

    public PaymentContentType(String str, int i, int i2) {
        this.value = i2;
    }
}
