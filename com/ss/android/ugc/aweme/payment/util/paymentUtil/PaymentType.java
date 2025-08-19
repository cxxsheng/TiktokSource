package com.ss.android.ugc.aweme.payment.util.paymentUtil;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class PaymentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PaymentType[] $VALUES;
    public static final PaymentType LVIDEO_IAA;
    public static final PaymentType LVIDEO_IAP;
    public static final PaymentType LVIDEO_VIP;
    public static final PaymentType PLAYLET_AHEAD;
    public static final PaymentType PLAYLET_IAA;
    public static final PaymentType PLAYLET_IAP;
    public static final PaymentType PLAYLET_VIP_CARD;
    public static final PaymentType UNKNOW;

    public static EnumEntries<PaymentType> getEntries() {
        return $ENTRIES;
    }

    public static PaymentType[] values() {
        return (PaymentType[]) $VALUES.clone();
    }

    static {
        PaymentType paymentType = new PaymentType("PLAYLET_IAA", 0);
        PLAYLET_IAA = paymentType;
        PaymentType paymentType2 = new PaymentType("PLAYLET_IAP", 1);
        PLAYLET_IAP = paymentType2;
        PaymentType paymentType3 = new PaymentType("PLAYLET_VIP_CARD", 2);
        PLAYLET_VIP_CARD = paymentType3;
        PaymentType paymentType4 = new PaymentType("PLAYLET_AHEAD", 3);
        PLAYLET_AHEAD = paymentType4;
        PaymentType paymentType5 = new PaymentType("LVIDEO_IAA", 4);
        LVIDEO_IAA = paymentType5;
        PaymentType paymentType6 = new PaymentType("LVIDEO_IAP", 5);
        LVIDEO_IAP = paymentType6;
        PaymentType paymentType7 = new PaymentType("LVIDEO_VIP", 6);
        LVIDEO_VIP = paymentType7;
        PaymentType paymentType8 = new PaymentType("UNKNOW", 7);
        UNKNOW = paymentType8;
        PaymentType[] paymentTypeArr = {paymentType, paymentType2, paymentType3, paymentType4, paymentType5, paymentType6, paymentType7, paymentType8};
        $VALUES = paymentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paymentTypeArr);
    }

    public static PaymentType valueOf(String str) {
        return (PaymentType) Enum.valueOf(PaymentType.class, str);
    }

    public PaymentType(String str, int i) {
    }
}
