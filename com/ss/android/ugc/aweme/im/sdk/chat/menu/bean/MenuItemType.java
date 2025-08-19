package com.ss.android.ugc.aweme.im.sdk.chat.menu.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class MenuItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MenuItemType[] $VALUES;
    public static final MenuItemType JUMP;
    public static final MenuItemType REPLY;
    public static final MenuItemType SUB_MENU;
    public final int type;

    public static EnumEntries<MenuItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static MenuItemType[] values() {
        return (MenuItemType[]) $VALUES.clone();
    }

    static {
        MenuItemType menuItemType = new MenuItemType("SUB_MENU", 0, 1);
        SUB_MENU = menuItemType;
        MenuItemType menuItemType2 = new MenuItemType("REPLY", 1, 2);
        REPLY = menuItemType2;
        MenuItemType menuItemType3 = new MenuItemType("JUMP", 2, 3);
        JUMP = menuItemType3;
        MenuItemType[] menuItemTypeArr = {menuItemType, menuItemType2, menuItemType3};
        $VALUES = menuItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(menuItemTypeArr);
    }

    public static MenuItemType valueOf(String str) {
        return (MenuItemType) Enum.valueOf(MenuItemType.class, str);
    }

    public MenuItemType(String str, int i, int i2) {
        this.type = i2;
    }
}
