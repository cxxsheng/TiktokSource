package com.bytedance.android.shopping.feed.fullproductinflow.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class EntryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntryType[] $VALUES;
    public static final EntryType BOOK_MARK;
    public static final EntryType COMMENT;
    public static final EntryType SHOP;
    public static final EntryType UN_KNOWN;
    public final int type;

    public static EnumEntries<EntryType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static EntryType[] values() {
        return (EntryType[]) $VALUES.clone();
    }

    static {
        EntryType entryType = new EntryType("UN_KNOWN", 0, 0);
        UN_KNOWN = entryType;
        EntryType entryType2 = new EntryType("SHOP", 1, 1);
        SHOP = entryType2;
        EntryType entryType3 = new EntryType("COMMENT", 2, 2);
        COMMENT = entryType3;
        EntryType entryType4 = new EntryType("BOOK_MARK", 3, 3);
        BOOK_MARK = entryType4;
        EntryType[] entryTypeArr = {entryType, entryType2, entryType3, entryType4};
        $VALUES = entryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entryTypeArr);
    }

    public static EntryType valueOf(String str) {
        return (EntryType) Enum.valueOf(EntryType.class, str);
    }

    public EntryType(String str, int i, int i2) {
        this.type = i2;
    }
}
