package com.bytedance.android.livesdk.livecommerce.network.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PromotionHeaderStoreEntranceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionHeaderStoreEntranceType[] $VALUES;
    public static final PromotionHeaderStoreEntranceType DEFAULT;
    public static final PromotionHeaderStoreEntranceType FUSION;
    public final String value;

    public static EnumEntries<PromotionHeaderStoreEntranceType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PromotionHeaderStoreEntranceType[] values() {
        return (PromotionHeaderStoreEntranceType[]) $VALUES.clone();
    }

    static {
        PromotionHeaderStoreEntranceType promotionHeaderStoreEntranceType = new PromotionHeaderStoreEntranceType("DEFAULT", 0, "live_cart");
        DEFAULT = promotionHeaderStoreEntranceType;
        PromotionHeaderStoreEntranceType promotionHeaderStoreEntranceType2 = new PromotionHeaderStoreEntranceType("FUSION", 1, "live_cart_fusion");
        FUSION = promotionHeaderStoreEntranceType2;
        PromotionHeaderStoreEntranceType[] promotionHeaderStoreEntranceTypeArr = {promotionHeaderStoreEntranceType, promotionHeaderStoreEntranceType2};
        $VALUES = promotionHeaderStoreEntranceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionHeaderStoreEntranceTypeArr);
    }

    public static PromotionHeaderStoreEntranceType valueOf(String str) {
        return (PromotionHeaderStoreEntranceType) Enum.valueOf(PromotionHeaderStoreEntranceType.class, str);
    }

    public PromotionHeaderStoreEntranceType(String str, int i, String str2) {
        this.value = str2;
    }
}
