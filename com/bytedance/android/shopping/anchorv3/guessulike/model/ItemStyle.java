package com.bytedance.android.shopping.anchorv3.guessulike.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ItemStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemStyle[] $VALUES;
    public static final ItemStyle NORMAL = new ItemStyle("NORMAL", 0);
    public static final ItemStyle MORE = new ItemStyle("MORE", 1);
    public static final ItemStyle SUB = new ItemStyle("SUB", 2);

    public static final /* synthetic */ ItemStyle[] $values() {
        return new ItemStyle[]{NORMAL, MORE, SUB};
    }

    public static EnumEntries<ItemStyle> getEntries() {
        return $ENTRIES;
    }

    public static ItemStyle[] values() {
        return (ItemStyle[]) $VALUES.clone();
    }

    static {
        ItemStyle[] itemStyleArr$values = $values();
        $VALUES = itemStyleArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(itemStyleArr$values);
    }

    public static ItemStyle valueOf(String str) {
        return (ItemStyle) Enum.valueOf(ItemStyle.class, str);
    }

    public ItemStyle(String str, int i) {
    }
}
