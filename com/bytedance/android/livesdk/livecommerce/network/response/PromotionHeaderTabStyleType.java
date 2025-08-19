package com.bytedance.android.livesdk.livecommerce.network.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PromotionHeaderTabStyleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionHeaderTabStyleType[] $VALUES;
    public static final PromotionHeaderTabStyleType DEFAULT;
    public static final PromotionHeaderTabStyleType DESIGN_UPGRADE;
    public static final PromotionHeaderTabStyleType NO_BORDER;
    public static final PromotionHeaderTabStyleType ROUND_RECT;
    public final int value;

    public static EnumEntries<PromotionHeaderTabStyleType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PromotionHeaderTabStyleType[] values() {
        return (PromotionHeaderTabStyleType[]) $VALUES.clone();
    }

    static {
        PromotionHeaderTabStyleType promotionHeaderTabStyleType = new PromotionHeaderTabStyleType("DEFAULT", 0, 0);
        DEFAULT = promotionHeaderTabStyleType;
        PromotionHeaderTabStyleType promotionHeaderTabStyleType2 = new PromotionHeaderTabStyleType("NO_BORDER", 1, 1);
        NO_BORDER = promotionHeaderTabStyleType2;
        PromotionHeaderTabStyleType promotionHeaderTabStyleType3 = new PromotionHeaderTabStyleType("ROUND_RECT", 2, 2);
        ROUND_RECT = promotionHeaderTabStyleType3;
        PromotionHeaderTabStyleType promotionHeaderTabStyleType4 = new PromotionHeaderTabStyleType("DESIGN_UPGRADE", 3, 3);
        DESIGN_UPGRADE = promotionHeaderTabStyleType4;
        PromotionHeaderTabStyleType[] promotionHeaderTabStyleTypeArr = {promotionHeaderTabStyleType, promotionHeaderTabStyleType2, promotionHeaderTabStyleType3, promotionHeaderTabStyleType4};
        $VALUES = promotionHeaderTabStyleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionHeaderTabStyleTypeArr);
    }

    public static PromotionHeaderTabStyleType valueOf(String str) {
        return (PromotionHeaderTabStyleType) Enum.valueOf(PromotionHeaderTabStyleType.class, str);
    }

    public PromotionHeaderTabStyleType(String str, int i, int i2) {
        this.value = i2;
    }
}
