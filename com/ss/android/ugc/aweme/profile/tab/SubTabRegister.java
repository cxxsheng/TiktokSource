package com.ss.android.ugc.aweme.profile.tab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class SubTabRegister {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubTabRegister[] $VALUES;
    public static final SubTabRegister FAVORITE_COMMENT_SUB_TAB;
    public static final SubTabRegister FAVORITE_PUBLIC_SUB_TAB;
    public static final SubTabRegister FAVORITE_SUB_TAB_ONLINE;
    public static final SubTabRegister MENTION_SUB_TAB;
    public String tabNameBackup;
    public final int tabType;

    public static EnumEntries<SubTabRegister> getEntries() {
        return $ENTRIES;
    }

    public final String getTabNameBackup() {
        return this.tabNameBackup;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public static SubTabRegister[] values() {
        return (SubTabRegister[]) $VALUES.clone();
    }

    static {
        SubTabRegister subTabRegister = new SubTabRegister("FAVORITE_PUBLIC_SUB_TAB", 0, 1, "作品");
        FAVORITE_PUBLIC_SUB_TAB = subTabRegister;
        SubTabRegister subTabRegister2 = new SubTabRegister("FAVORITE_COMMENT_SUB_TAB", 1, 2, "评论");
        FAVORITE_COMMENT_SUB_TAB = subTabRegister2;
        SubTabRegister subTabRegister3 = new SubTabRegister("FAVORITE_SUB_TAB_ONLINE", 2, 3, "线上喜欢的作品");
        FAVORITE_SUB_TAB_ONLINE = subTabRegister3;
        SubTabRegister subTabRegister4 = new SubTabRegister("MENTION_SUB_TAB", 3, 4, "来自朋友");
        MENTION_SUB_TAB = subTabRegister4;
        SubTabRegister[] subTabRegisterArr = {subTabRegister, subTabRegister2, subTabRegister3, subTabRegister4};
        $VALUES = subTabRegisterArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subTabRegisterArr);
    }

    public final void setTabNameBackup(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabNameBackup = str;
    }

    public static SubTabRegister valueOf(String str) {
        return (SubTabRegister) Enum.valueOf(SubTabRegister.class, str);
    }

    public SubTabRegister(String str, int i, int i2, String str2) {
        this.tabType = i2;
        this.tabNameBackup = str2;
    }
}
