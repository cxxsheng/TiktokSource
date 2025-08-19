package com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class DrawerOpt {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DrawerOpt[] $VALUES;
    public static final DrawerOpt Add;
    public static final DrawerOpt Delete;
    public static final DrawerOpt Update;
    public final int opt;

    public static EnumEntries<DrawerOpt> getEntries() {
        return $ENTRIES;
    }

    public final int getOpt() {
        return this.opt;
    }

    public static DrawerOpt[] values() {
        return (DrawerOpt[]) $VALUES.clone();
    }

    static {
        DrawerOpt drawerOpt = new DrawerOpt("Add", 0, 1);
        Add = drawerOpt;
        DrawerOpt drawerOpt2 = new DrawerOpt("Delete", 1, -1);
        Delete = drawerOpt2;
        DrawerOpt drawerOpt3 = new DrawerOpt("Update", 2, 0);
        Update = drawerOpt3;
        DrawerOpt[] drawerOptArr = {drawerOpt, drawerOpt2, drawerOpt3};
        $VALUES = drawerOptArr;
        $ENTRIES = EnumEntriesKt.enumEntries(drawerOptArr);
    }

    public static DrawerOpt valueOf(String str) {
        return (DrawerOpt) Enum.valueOf(DrawerOpt.class, str);
    }

    public DrawerOpt(String str, int i, int i2) {
        this.opt = i2;
    }
}
