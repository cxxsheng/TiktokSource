package com.bytedance.android.shopping.skubuy.constant;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class PayShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PayShowType[] $VALUES;
    public static final PayShowType AUCTION;
    public static final PayShowType DEFAULT;
    public static final PayShowType NO_PAYMENT;
    public static final PayShowType ONLY_METHOD;
    public final String rawValue;

    public static EnumEntries<PayShowType> getEntries() {
        return $ENTRIES;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    public static PayShowType[] values() {
        return (PayShowType[]) $VALUES.clone();
    }

    static {
        PayShowType payShowType = new PayShowType("DEFAULT", 0, "0");
        DEFAULT = payShowType;
        PayShowType payShowType2 = new PayShowType("AUCTION", 1, ProfileManager.VERSION);
        AUCTION = payShowType2;
        PayShowType payShowType3 = new PayShowType("NO_PAYMENT", 2, "2");
        NO_PAYMENT = payShowType3;
        PayShowType payShowType4 = new PayShowType("ONLY_METHOD", 3, "3");
        ONLY_METHOD = payShowType4;
        PayShowType[] payShowTypeArr = {payShowType, payShowType2, payShowType3, payShowType4};
        $VALUES = payShowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(payShowTypeArr);
    }

    public static PayShowType valueOf(String str) {
        return (PayShowType) Enum.valueOf(PayShowType.class, str);
    }

    public PayShowType(String str, int i, String str2) {
        this.rawValue = str2;
    }
}
