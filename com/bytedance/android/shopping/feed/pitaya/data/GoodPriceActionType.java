package com.bytedance.android.shopping.feed.pitaya.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GoodPriceActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GoodPriceActionType[] $VALUES;
    public static final GoodPriceActionType DELETE;
    public final String type = "delete";

    public static EnumEntries<GoodPriceActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static GoodPriceActionType[] values() {
        return (GoodPriceActionType[]) $VALUES.clone();
    }

    static {
        GoodPriceActionType goodPriceActionType = new GoodPriceActionType();
        DELETE = goodPriceActionType;
        GoodPriceActionType[] goodPriceActionTypeArr = {goodPriceActionType};
        $VALUES = goodPriceActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(goodPriceActionTypeArr);
    }

    public static GoodPriceActionType valueOf(String str) {
        return (GoodPriceActionType) Enum.valueOf(GoodPriceActionType.class, str);
    }
}
