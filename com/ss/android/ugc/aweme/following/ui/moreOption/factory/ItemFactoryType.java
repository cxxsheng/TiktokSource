package com.ss.android.ugc.aweme.following.ui.moreOption.factory;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ItemFactoryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemFactoryType[] $VALUES;
    public static final ItemFactoryType CardItemFactory;
    public static final ItemFactoryType ListItemFactory;
    public static final ItemFactoryType PopupItemFactory;

    public static EnumEntries<ItemFactoryType> getEntries() {
        return $ENTRIES;
    }

    public static ItemFactoryType[] values() {
        return (ItemFactoryType[]) $VALUES.clone();
    }

    static {
        ItemFactoryType itemFactoryType = new ItemFactoryType("CardItemFactory", 0);
        CardItemFactory = itemFactoryType;
        ItemFactoryType itemFactoryType2 = new ItemFactoryType("ListItemFactory", 1);
        ListItemFactory = itemFactoryType2;
        ItemFactoryType itemFactoryType3 = new ItemFactoryType("PopupItemFactory", 2);
        PopupItemFactory = itemFactoryType3;
        ItemFactoryType[] itemFactoryTypeArr = {itemFactoryType, itemFactoryType2, itemFactoryType3};
        $VALUES = itemFactoryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemFactoryTypeArr);
    }

    public static ItemFactoryType valueOf(String str) {
        return (ItemFactoryType) Enum.valueOf(ItemFactoryType.class, str);
    }

    public ItemFactoryType(String str, int i) {
    }
}
