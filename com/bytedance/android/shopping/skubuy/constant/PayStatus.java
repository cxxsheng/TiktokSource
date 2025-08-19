package com.bytedance.android.shopping.skubuy.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PayStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayStatus[] $VALUES;
    public static final PayStatus SUCCESS;
    public final int rawValue = 1;

    public static EnumEntries<PayStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    public static PayStatus[] values() {
        return (PayStatus[]) $VALUES.clone();
    }

    static {
        PayStatus payStatus = new PayStatus();
        SUCCESS = payStatus;
        PayStatus[] payStatusArr = {payStatus};
        $VALUES = payStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payStatusArr);
    }

    public static PayStatus valueOf(String str) {
        return (PayStatus) Enum.valueOf(PayStatus.class, str);
    }
}
