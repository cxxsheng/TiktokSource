package com.ss.android.ugc.aweme.miniluna.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DiversionBottomBarAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DiversionBottomBarAction[] $VALUES;
    public static final DiversionBottomBarAction FirstMusicArrived;
    public static final DiversionBottomBarAction Init;
    public static final DiversionBottomBarAction MusicChange;
    public static final DiversionBottomBarAction UserInfoArrived;
    public static final DiversionBottomBarAction VipStatusChanged;

    public static EnumEntries<DiversionBottomBarAction> getEntries() {
        return $ENTRIES;
    }

    public static DiversionBottomBarAction[] values() {
        return (DiversionBottomBarAction[]) $VALUES.clone();
    }

    static {
        DiversionBottomBarAction diversionBottomBarAction = new DiversionBottomBarAction("Init", 0);
        Init = diversionBottomBarAction;
        DiversionBottomBarAction diversionBottomBarAction2 = new DiversionBottomBarAction("FirstMusicArrived", 1);
        FirstMusicArrived = diversionBottomBarAction2;
        DiversionBottomBarAction diversionBottomBarAction3 = new DiversionBottomBarAction("MusicChange", 2);
        MusicChange = diversionBottomBarAction3;
        DiversionBottomBarAction diversionBottomBarAction4 = new DiversionBottomBarAction("UserInfoArrived", 3);
        UserInfoArrived = diversionBottomBarAction4;
        DiversionBottomBarAction diversionBottomBarAction5 = new DiversionBottomBarAction("VipStatusChanged", 4);
        VipStatusChanged = diversionBottomBarAction5;
        DiversionBottomBarAction[] diversionBottomBarActionArr = {diversionBottomBarAction, diversionBottomBarAction2, diversionBottomBarAction3, diversionBottomBarAction4, diversionBottomBarAction5};
        $VALUES = diversionBottomBarActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(diversionBottomBarActionArr);
    }

    public static DiversionBottomBarAction valueOf(String str) {
        return (DiversionBottomBarAction) Enum.valueOf(DiversionBottomBarAction.class, str);
    }

    public DiversionBottomBarAction(String str, int i) {
    }
}
