package com.ss.android.ugc.aweme.im.sdk.chat.menu.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class AddType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddType[] $VALUES;
    public static final AddType MENU;
    public static final AddType SHOW_MENU;
    public static final AddType SHOW_SUB_MENU;
    public static final AddType SUB_MENU;
    public static final AddType SWAP;
    public final int type;

    public static EnumEntries<AddType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static AddType[] values() {
        return (AddType[]) $VALUES.clone();
    }

    static {
        AddType addType = new AddType("MENU", 0, 1);
        MENU = addType;
        AddType addType2 = new AddType("SUB_MENU", 1, 2);
        SUB_MENU = addType2;
        AddType addType3 = new AddType("SHOW_MENU", 2, 3);
        SHOW_MENU = addType3;
        AddType addType4 = new AddType("SHOW_SUB_MENU", 3, 4);
        SHOW_SUB_MENU = addType4;
        AddType addType5 = new AddType("SWAP", 4, 5);
        SWAP = addType5;
        AddType[] addTypeArr = {addType, addType2, addType3, addType4, addType5};
        $VALUES = addTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addTypeArr);
    }

    public static AddType valueOf(String str) {
        return (AddType) Enum.valueOf(AddType.class, str);
    }

    public AddType(String str, int i, int i2) {
        this.type = i2;
    }
}
