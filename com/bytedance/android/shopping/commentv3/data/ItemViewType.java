package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ItemViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemViewType[] $VALUES;
    public static final ItemViewType LYNX;
    public static final ItemViewType NATIVE;
    public static final ItemViewType SLICE;
    public static final ItemViewType SLICE_COMMENT_HEAD;
    public static final ItemViewType SLICE_COMMENT_MEDIA;
    public static final ItemViewType SLICE_SORT_HEADER;
    public static final ItemViewType SLICE_TAB_FILTER;
    public final int type;

    public static EnumEntries<ItemViewType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ItemViewType[] values() {
        return (ItemViewType[]) $VALUES.clone();
    }

    static {
        ItemViewType itemViewType = new ItemViewType("SLICE", 0, 1);
        SLICE = itemViewType;
        ItemViewType itemViewType2 = new ItemViewType("LYNX", 1, 2);
        LYNX = itemViewType2;
        ItemViewType itemViewType3 = new ItemViewType("NATIVE", 2, 3);
        NATIVE = itemViewType3;
        ItemViewType itemViewType4 = new ItemViewType("SLICE_TAB_FILTER", 3, 101);
        SLICE_TAB_FILTER = itemViewType4;
        ItemViewType itemViewType5 = new ItemViewType("SLICE_SORT_HEADER", 4, 102);
        SLICE_SORT_HEADER = itemViewType5;
        ItemViewType itemViewType6 = new ItemViewType("SLICE_COMMENT_HEAD", 5, 103);
        SLICE_COMMENT_HEAD = itemViewType6;
        ItemViewType itemViewType7 = new ItemViewType("SLICE_COMMENT_MEDIA", 6, 104);
        SLICE_COMMENT_MEDIA = itemViewType7;
        ItemViewType[] itemViewTypeArr = {itemViewType, itemViewType2, itemViewType3, itemViewType4, itemViewType5, itemViewType6, itemViewType7};
        $VALUES = itemViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemViewTypeArr);
    }

    public static ItemViewType valueOf(String str) {
        return (ItemViewType) Enum.valueOf(ItemViewType.class, str);
    }

    public ItemViewType(String str, int i, int i2) {
        this.type = i2;
    }
}
