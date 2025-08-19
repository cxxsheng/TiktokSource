package com.ss.android.ugc.aweme.im.picker.rips.list.content;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class ItemChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemChangeType[] $VALUES;
    public static final ItemChangeType ITEM_CHANGE;
    public static final ItemChangeType NOTIFY;
    public final int type;

    public static EnumEntries<ItemChangeType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ItemChangeType[] values() {
        return (ItemChangeType[]) $VALUES.clone();
    }

    static {
        ItemChangeType itemChangeType = new ItemChangeType("NOTIFY", 0, 0);
        NOTIFY = itemChangeType;
        ItemChangeType itemChangeType2 = new ItemChangeType("ITEM_CHANGE", 1, 1);
        ITEM_CHANGE = itemChangeType2;
        ItemChangeType[] itemChangeTypeArr = {itemChangeType, itemChangeType2};
        $VALUES = itemChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemChangeTypeArr);
    }

    public static ItemChangeType valueOf(String str) {
        return (ItemChangeType) Enum.valueOf(ItemChangeType.class, str);
    }

    public ItemChangeType(String str, int i, int i2) {
        this.type = i2;
    }
}
