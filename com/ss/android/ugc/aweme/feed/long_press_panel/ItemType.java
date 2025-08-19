package com.ss.android.ugc.aweme.feed.long_press_panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemType[] $VALUES;
    public static final ItemType LIVE_1ST;
    public static final ItemType LIVE_2ND;
    public final int value;

    public static EnumEntries<ItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ItemType[] values() {
        return (ItemType[]) $VALUES.clone();
    }

    static {
        ItemType itemType = new ItemType("LIVE_1ST", 0, 1);
        LIVE_1ST = itemType;
        ItemType itemType2 = new ItemType("LIVE_2ND", 1, 2);
        LIVE_2ND = itemType2;
        ItemType[] itemTypeArr = {itemType, itemType2};
        $VALUES = itemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemTypeArr);
    }

    public static ItemType valueOf(String str) {
        return (ItemType) Enum.valueOf(ItemType.class, str);
    }

    public ItemType(String str, int i, int i2) {
        this.value = i2;
    }
}
