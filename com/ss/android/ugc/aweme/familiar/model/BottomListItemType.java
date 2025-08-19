package com.ss.android.ugc.aweme.familiar.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class BottomListItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BottomListItemType[] $VALUES;
    public static final BottomListItemType SAVE_ALL_PART_MATERIAL;
    public static final BottomListItemType SAVE_CURRENT_ITEM;
    public static final BottomListItemType SAVE_SELECT_PART_MATERIAL;

    public static EnumEntries<BottomListItemType> getEntries() {
        return $ENTRIES;
    }

    public static BottomListItemType[] values() {
        return (BottomListItemType[]) $VALUES.clone();
    }

    static {
        BottomListItemType bottomListItemType = new BottomListItemType("SAVE_CURRENT_ITEM", 0);
        SAVE_CURRENT_ITEM = bottomListItemType;
        BottomListItemType bottomListItemType2 = new BottomListItemType("SAVE_SELECT_PART_MATERIAL", 1);
        SAVE_SELECT_PART_MATERIAL = bottomListItemType2;
        BottomListItemType bottomListItemType3 = new BottomListItemType("SAVE_ALL_PART_MATERIAL", 2);
        SAVE_ALL_PART_MATERIAL = bottomListItemType3;
        BottomListItemType[] bottomListItemTypeArr = {bottomListItemType, bottomListItemType2, bottomListItemType3};
        $VALUES = bottomListItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bottomListItemTypeArr);
    }

    public static BottomListItemType valueOf(String str) {
        return (BottomListItemType) Enum.valueOf(BottomListItemType.class, str);
    }

    public BottomListItemType(String str, int i) {
    }
}
