package com.bytedance.android.shopping.model.buynow;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BuyNowPrefetchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowPrefetchType[] $VALUES;
    public static final BuyNowPrefetchType CLICK;
    public static final BuyNowPrefetchType FIRST_SHOW;

    public static EnumEntries<BuyNowPrefetchType> getEntries() {
        return $ENTRIES;
    }

    public static BuyNowPrefetchType[] values() {
        return (BuyNowPrefetchType[]) $VALUES.clone();
    }

    static {
        BuyNowPrefetchType buyNowPrefetchType = new BuyNowPrefetchType("FIRST_SHOW", 0);
        FIRST_SHOW = buyNowPrefetchType;
        BuyNowPrefetchType buyNowPrefetchType2 = new BuyNowPrefetchType("CLICK", 1);
        CLICK = buyNowPrefetchType2;
        BuyNowPrefetchType[] buyNowPrefetchTypeArr = {buyNowPrefetchType, buyNowPrefetchType2};
        $VALUES = buyNowPrefetchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowPrefetchTypeArr);
    }

    public static BuyNowPrefetchType valueOf(String str) {
        return (BuyNowPrefetchType) Enum.valueOf(BuyNowPrefetchType.class, str);
    }

    public BuyNowPrefetchType(String str, int i) {
    }
}
