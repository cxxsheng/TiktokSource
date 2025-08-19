package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class PayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayStatus[] $VALUES;
    public static final PayStatus CANCEL;
    public static final PayStatus FAILURE;
    public static final PayStatus SUCCESS;
    public static final PayStatus TIME_OUT;
    public final int type;

    public static EnumEntries<PayStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PayStatus[] values() {
        return (PayStatus[]) $VALUES.clone();
    }

    static {
        PayStatus payStatus = new PayStatus("FAILURE", 0, 0);
        FAILURE = payStatus;
        PayStatus payStatus2 = new PayStatus("CANCEL", 1, 1);
        CANCEL = payStatus2;
        PayStatus payStatus3 = new PayStatus("SUCCESS", 2, 2);
        SUCCESS = payStatus3;
        PayStatus payStatus4 = new PayStatus("TIME_OUT", 3, 3);
        TIME_OUT = payStatus4;
        PayStatus[] payStatusArr = {payStatus, payStatus2, payStatus3, payStatus4};
        $VALUES = payStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payStatusArr);
    }

    public static PayStatus valueOf(String str) {
        return (PayStatus) Enum.valueOf(PayStatus.class, str);
    }

    public PayStatus(String str, int i, int i2) {
        this.type = i2;
    }
}
