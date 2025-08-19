package com.ss.android.ugc.aweme.localize.service.init;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class InitTaskFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitTaskFrom[] $VALUES;
    public static final InitTaskFrom ColdLaunch;
    public static final InitTaskFrom HotLaunch;
    public static final InitTaskFrom SwitchAccount;

    public static EnumEntries<InitTaskFrom> getEntries() {
        return $ENTRIES;
    }

    public static InitTaskFrom[] values() {
        return (InitTaskFrom[]) $VALUES.clone();
    }

    static {
        InitTaskFrom initTaskFrom = new InitTaskFrom("ColdLaunch", 0);
        ColdLaunch = initTaskFrom;
        InitTaskFrom initTaskFrom2 = new InitTaskFrom("HotLaunch", 1);
        HotLaunch = initTaskFrom2;
        InitTaskFrom initTaskFrom3 = new InitTaskFrom("SwitchAccount", 2);
        SwitchAccount = initTaskFrom3;
        InitTaskFrom[] initTaskFromArr = {initTaskFrom, initTaskFrom2, initTaskFrom3};
        $VALUES = initTaskFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initTaskFromArr);
    }

    public static InitTaskFrom valueOf(String str) {
        return (InitTaskFrom) Enum.valueOf(InitTaskFrom.class, str);
    }

    public InitTaskFrom(String str, int i) {
    }
}
