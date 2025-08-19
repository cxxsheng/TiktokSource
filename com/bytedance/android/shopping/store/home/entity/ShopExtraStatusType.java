package com.bytedance.android.shopping.store.home.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ShopExtraStatusType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopExtraStatusType[] $VALUES;
    public static final ShopExtraStatusType NON_OPERATE_STATUS;
    public final int type = 1;

    public static EnumEntries<ShopExtraStatusType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ShopExtraStatusType[] values() {
        return (ShopExtraStatusType[]) $VALUES.clone();
    }

    static {
        ShopExtraStatusType shopExtraStatusType = new ShopExtraStatusType();
        NON_OPERATE_STATUS = shopExtraStatusType;
        ShopExtraStatusType[] shopExtraStatusTypeArr = {shopExtraStatusType};
        $VALUES = shopExtraStatusTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopExtraStatusTypeArr);
    }

    public static ShopExtraStatusType valueOf(String str) {
        return (ShopExtraStatusType) Enum.valueOf(ShopExtraStatusType.class, str);
    }
}
