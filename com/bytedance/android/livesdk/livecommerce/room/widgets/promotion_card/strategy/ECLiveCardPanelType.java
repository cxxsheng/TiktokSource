package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.strategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECLiveCardPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECLiveCardPanelType[] $VALUES;
    public static final ECLiveCardPanelType GOODS_DETAIL;
    public static final ECLiveCardPanelType ORDER;
    public static final ECLiveCardPanelType OTHERS;
    public static final ECLiveCardPanelType SKU;

    public static EnumEntries<ECLiveCardPanelType> getEntries() {
        return $ENTRIES;
    }

    public static ECLiveCardPanelType[] values() {
        return (ECLiveCardPanelType[]) $VALUES.clone();
    }

    static {
        ECLiveCardPanelType eCLiveCardPanelType = new ECLiveCardPanelType("GOODS_DETAIL", 0);
        GOODS_DETAIL = eCLiveCardPanelType;
        ECLiveCardPanelType eCLiveCardPanelType2 = new ECLiveCardPanelType("SKU", 1);
        SKU = eCLiveCardPanelType2;
        ECLiveCardPanelType eCLiveCardPanelType3 = new ECLiveCardPanelType("ORDER", 2);
        ORDER = eCLiveCardPanelType3;
        ECLiveCardPanelType eCLiveCardPanelType4 = new ECLiveCardPanelType("OTHERS", 3);
        OTHERS = eCLiveCardPanelType4;
        ECLiveCardPanelType[] eCLiveCardPanelTypeArr = {eCLiveCardPanelType, eCLiveCardPanelType2, eCLiveCardPanelType3, eCLiveCardPanelType4};
        $VALUES = eCLiveCardPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCLiveCardPanelTypeArr);
    }

    public static ECLiveCardPanelType valueOf(String str) {
        return (ECLiveCardPanelType) Enum.valueOf(ECLiveCardPanelType.class, str);
    }

    public ECLiveCardPanelType(String str, int i) {
    }
}
