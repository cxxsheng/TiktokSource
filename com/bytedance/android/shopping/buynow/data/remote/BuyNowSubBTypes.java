package com.bytedance.android.shopping.buynow.data.remote;

import X.C0UN4;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BuyNowSubBTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowSubBTypes[] $VALUES;
    public static final C0UN4 Companion;
    public static final BuyNowSubBTypes H5;
    public static final BuyNowSubBTypes MICRO;
    public static final BuyNowSubBTypes NATIVE;
    public static final BuyNowSubBTypes TOUTIAO;
    public static final BuyNowSubBTypes TOUTIAOLITE;
    public static final BuyNowSubBTypes UNKNOWN;
    public final int type;

    public static EnumEntries<BuyNowSubBTypes> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static BuyNowSubBTypes[] values() {
        return (BuyNowSubBTypes[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0UN4] */
    static {
        BuyNowSubBTypes buyNowSubBTypes = new BuyNowSubBTypes("UNKNOWN", 0, 0);
        UNKNOWN = buyNowSubBTypes;
        BuyNowSubBTypes buyNowSubBTypes2 = new BuyNowSubBTypes("NATIVE", 1, 1);
        NATIVE = buyNowSubBTypes2;
        BuyNowSubBTypes buyNowSubBTypes3 = new BuyNowSubBTypes("MICRO", 2, 2);
        MICRO = buyNowSubBTypes3;
        BuyNowSubBTypes buyNowSubBTypes4 = new BuyNowSubBTypes("H5", 3, 3);
        H5 = buyNowSubBTypes4;
        BuyNowSubBTypes buyNowSubBTypes5 = new BuyNowSubBTypes("TOUTIAO", 4, 13);
        TOUTIAO = buyNowSubBTypes5;
        BuyNowSubBTypes buyNowSubBTypes6 = new BuyNowSubBTypes("TOUTIAOLITE", 5, 35);
        TOUTIAOLITE = buyNowSubBTypes6;
        BuyNowSubBTypes[] buyNowSubBTypesArr = {buyNowSubBTypes, buyNowSubBTypes2, buyNowSubBTypes3, buyNowSubBTypes4, buyNowSubBTypes5, buyNowSubBTypes6};
        $VALUES = buyNowSubBTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowSubBTypesArr);
        Companion = new Object() { // from class: X.0UN4
        };
    }

    public static BuyNowSubBTypes valueOf(String str) {
        return (BuyNowSubBTypes) Enum.valueOf(BuyNowSubBTypes.class, str);
    }

    public BuyNowSubBTypes(String str, int i, int i2) {
        this.type = i2;
    }
}
