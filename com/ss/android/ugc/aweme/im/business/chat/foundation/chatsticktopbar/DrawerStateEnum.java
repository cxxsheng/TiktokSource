package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class DrawerStateEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DrawerStateEnum[] $VALUES;
    public static final DrawerStateEnum DrawerClose;
    public static final DrawerStateEnum DrawerOpen;
    public static final DrawerStateEnum DrawerSingle;
    public final int state;

    public static EnumEntries<DrawerStateEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static DrawerStateEnum[] values() {
        return (DrawerStateEnum[]) $VALUES.clone();
    }

    static {
        DrawerStateEnum drawerStateEnum = new DrawerStateEnum("DrawerOpen", 0, 1);
        DrawerOpen = drawerStateEnum;
        DrawerStateEnum drawerStateEnum2 = new DrawerStateEnum("DrawerClose", 1, 0);
        DrawerClose = drawerStateEnum2;
        DrawerStateEnum drawerStateEnum3 = new DrawerStateEnum("DrawerSingle", 2, -1);
        DrawerSingle = drawerStateEnum3;
        DrawerStateEnum[] drawerStateEnumArr = {drawerStateEnum, drawerStateEnum2, drawerStateEnum3};
        $VALUES = drawerStateEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(drawerStateEnumArr);
    }

    public static DrawerStateEnum valueOf(String str) {
        return (DrawerStateEnum) Enum.valueOf(DrawerStateEnum.class, str);
    }

    public DrawerStateEnum(String str, int i, int i2) {
        this.state = i2;
    }
}
