package com.ss.android.ugc.aweme.following.ui;

import X.C110H;
import X.C194820113v;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class FansSubTabRegister {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FansSubTabRegister[] $VALUES;
    public static final FansSubTabRegister MINE_FANS_SUB_TAB;
    public static final FansSubTabRegister NEW_FANS_SUB_TAB;
    public C110H instance;
    public final Class<? extends C110H> tabClass;
    public final String tabName;
    public final int tabType;

    public static EnumEntries<FansSubTabRegister> getEntries() {
        return $ENTRIES;
    }

    public final void destroy() {
        this.instance = null;
    }

    public final C110H getInstance() {
        return this.instance;
    }

    public final Class<? extends C110H> getTabClass() {
        return this.tabClass;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final int getTabType() {
        return this.tabType;
    }

    public static FansSubTabRegister[] values() {
        return (FansSubTabRegister[]) $VALUES.clone();
    }

    static {
        FansSubTabRegister fansSubTabRegister = new FansSubTabRegister(0, NewFansSubTabConfig.class, "NEW_FANS_SUB_TAB", "新粉丝", 1);
        NEW_FANS_SUB_TAB = fansSubTabRegister;
        FansSubTabRegister fansSubTabRegister2 = new FansSubTabRegister(1, C194820113v.class, "MINE_FANS_SUB_TAB", "我的粉丝", 2);
        MINE_FANS_SUB_TAB = fansSubTabRegister2;
        FansSubTabRegister[] fansSubTabRegisterArr = {fansSubTabRegister, fansSubTabRegister2};
        $VALUES = fansSubTabRegisterArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fansSubTabRegisterArr);
    }

    public final void setInstance(C110H c110h) {
        this.instance = c110h;
    }

    public static FansSubTabRegister valueOf(String str) {
        return (FansSubTabRegister) Enum.valueOf(FansSubTabRegister.class, str);
    }

    public FansSubTabRegister(int i, Class cls, String str, String str2, int i2) {
        this.tabType = i2;
        this.tabName = str2;
        this.tabClass = cls;
    }
}
