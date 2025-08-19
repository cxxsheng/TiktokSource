package com.bytedance.android.livesdk.livecommerce.define;

import X.C0OVD;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PromotionUpdateQueryFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionUpdateQueryFromType[] $VALUES;
    public static final C0OVD Companion;
    public static final PromotionUpdateQueryFromType FROM_CARD_WITH_LIST_CLOSE;
    public static final PromotionUpdateQueryFromType FROM_CARD_WITH_LIST_OPEN;
    public static final PromotionUpdateQueryFromType FROM_LIST_WITH_CARD_CLOSE;
    public static final PromotionUpdateQueryFromType FROM_LIST_WITH_CARD_OPEN;
    public final int value;

    public static EnumEntries<PromotionUpdateQueryFromType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PromotionUpdateQueryFromType[] values() {
        return (PromotionUpdateQueryFromType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0OVD] */
    static {
        PromotionUpdateQueryFromType promotionUpdateQueryFromType = new PromotionUpdateQueryFromType("FROM_CARD_WITH_LIST_CLOSE", 0, 1);
        FROM_CARD_WITH_LIST_CLOSE = promotionUpdateQueryFromType;
        PromotionUpdateQueryFromType promotionUpdateQueryFromType2 = new PromotionUpdateQueryFromType("FROM_CARD_WITH_LIST_OPEN", 1, 2);
        FROM_CARD_WITH_LIST_OPEN = promotionUpdateQueryFromType2;
        PromotionUpdateQueryFromType promotionUpdateQueryFromType3 = new PromotionUpdateQueryFromType("FROM_LIST_WITH_CARD_CLOSE", 2, 3);
        FROM_LIST_WITH_CARD_CLOSE = promotionUpdateQueryFromType3;
        PromotionUpdateQueryFromType promotionUpdateQueryFromType4 = new PromotionUpdateQueryFromType("FROM_LIST_WITH_CARD_OPEN", 3, 4);
        FROM_LIST_WITH_CARD_OPEN = promotionUpdateQueryFromType4;
        PromotionUpdateQueryFromType[] promotionUpdateQueryFromTypeArr = {promotionUpdateQueryFromType, promotionUpdateQueryFromType2, promotionUpdateQueryFromType3, promotionUpdateQueryFromType4};
        $VALUES = promotionUpdateQueryFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionUpdateQueryFromTypeArr);
        Companion = new Object() { // from class: X.0OVD
        };
    }

    public static PromotionUpdateQueryFromType valueOf(String str) {
        return (PromotionUpdateQueryFromType) Enum.valueOf(PromotionUpdateQueryFromType.class, str);
    }

    public PromotionUpdateQueryFromType(String str, int i, int i2) {
        this.value = i2;
    }
}
