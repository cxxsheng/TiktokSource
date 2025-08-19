package com.ss.android.ugc.aweme.following.ui.moreOption.option;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ItemType[] $VALUES;
    public static final ItemType CANCEL_FOLLOW;
    public static final ItemType CANCEL_TOP;
    public static final ItemType EDIT_REMARK_NAME;
    public static final ItemType EDIT_REMARK_NAME_LIGHT;
    public static final ItemType SETUP_GROUP;
    public static final ItemType SET_UPDATE_REMINDER;
    public static final ItemType SPECIAL_FOLLOW;
    public static final ItemType TOP;
    public static final ItemType TOP_SWITCH;
    public static final ItemType WATCH_VIDEO;
    public final String item;

    public static EnumEntries<ItemType> getEntries() {
        return $ENTRIES;
    }

    public final String getItem() {
        return this.item;
    }

    public static ItemType[] values() {
        return (ItemType[]) $VALUES.clone();
    }

    static {
        ItemType itemType = new ItemType("WATCH_VIDEO", 0, "watch_video");
        WATCH_VIDEO = itemType;
        ItemType itemType2 = new ItemType("TOP_SWITCH", 1, "top_switch");
        TOP_SWITCH = itemType2;
        ItemType itemType3 = new ItemType("CANCEL_FOLLOW", 2, "cancel_follow");
        CANCEL_FOLLOW = itemType3;
        ItemType itemType4 = new ItemType("EDIT_REMARK_NAME_LIGHT", 3, "edit_remark_name");
        EDIT_REMARK_NAME_LIGHT = itemType4;
        ItemType itemType5 = new ItemType("TOP", 4, "top");
        TOP = itemType5;
        ItemType itemType6 = new ItemType("CANCEL_TOP", 5, "cancel_top");
        CANCEL_TOP = itemType6;
        ItemType itemType7 = new ItemType("SETUP_GROUP", 6, "setup_group");
        SETUP_GROUP = itemType7;
        ItemType itemType8 = new ItemType("EDIT_REMARK_NAME", 7, "edit_remark_name");
        EDIT_REMARK_NAME = itemType8;
        ItemType itemType9 = new ItemType("SET_UPDATE_REMINDER", 8, "set_update_reminder");
        SET_UPDATE_REMINDER = itemType9;
        ItemType itemType10 = new ItemType("SPECIAL_FOLLOW", 9, "special_follow");
        SPECIAL_FOLLOW = itemType10;
        ItemType[] itemTypeArr = {itemType, itemType2, itemType3, itemType4, itemType5, itemType6, itemType7, itemType8, itemType9, itemType10};
        $VALUES = itemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(itemTypeArr);
    }

    public static ItemType valueOf(String str) {
        return (ItemType) Enum.valueOf(ItemType.class, str);
    }

    public ItemType(String str, int i, String str2) {
        this.item = str2;
    }
}
