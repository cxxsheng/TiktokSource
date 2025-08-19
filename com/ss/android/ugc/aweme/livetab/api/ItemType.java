package com.ss.android.ugc.aweme.livetab.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class ItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemType[] $VALUES;
    public static final ItemType EMPTY;
    public static final ItemType Live;
    public static final ItemType REPLAY;
    public final int type;

    public static EnumEntries<ItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ItemType[] values() {
        return (ItemType[]) $VALUES.clone();
    }

    static {
        ItemType itemType = new ItemType("EMPTY", 0, 0);
        EMPTY = itemType;
        ItemType itemType2 = new ItemType("Live", 1, 1);
        Live = itemType2;
        ItemType itemType3 = new ItemType("REPLAY", 2, 2);
        REPLAY = itemType3;
        ItemType[] itemTypeArr = {itemType, itemType2, itemType3};
        $VALUES = itemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemTypeArr);
    }

    public static ItemType valueOf(String str) {
        return (ItemType) Enum.valueOf(ItemType.class, str);
    }

    public ItemType(String str, int i, int i2) {
        this.type = i2;
    }
}
