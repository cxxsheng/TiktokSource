package com.ss.android.ugc.aweme.homepage.tablandback;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class TabLandBackCloseReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabLandBackCloseReason[] $VALUES;
    public static final TabLandBackCloseReason AUTO;
    public static final TabLandBackCloseReason BACKGROUND;
    public static final TabLandBackCloseReason CHANGE_TAB;
    public static final TabLandBackCloseReason CLICK;
    public static final TabLandBackCloseReason INVISIBLE;
    public final String desc;

    public static EnumEntries<TabLandBackCloseReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static TabLandBackCloseReason[] values() {
        return (TabLandBackCloseReason[]) $VALUES.clone();
    }

    static {
        TabLandBackCloseReason tabLandBackCloseReason = new TabLandBackCloseReason("AUTO", 0, "auto");
        AUTO = tabLandBackCloseReason;
        TabLandBackCloseReason tabLandBackCloseReason2 = new TabLandBackCloseReason("CLICK", 1, "click");
        CLICK = tabLandBackCloseReason2;
        TabLandBackCloseReason tabLandBackCloseReason3 = new TabLandBackCloseReason("BACKGROUND", 2, "background");
        BACKGROUND = tabLandBackCloseReason3;
        TabLandBackCloseReason tabLandBackCloseReason4 = new TabLandBackCloseReason("CHANGE_TAB", 3, "change_tab");
        CHANGE_TAB = tabLandBackCloseReason4;
        TabLandBackCloseReason tabLandBackCloseReason5 = new TabLandBackCloseReason("INVISIBLE", 4, "invisible");
        INVISIBLE = tabLandBackCloseReason5;
        TabLandBackCloseReason[] tabLandBackCloseReasonArr = {tabLandBackCloseReason, tabLandBackCloseReason2, tabLandBackCloseReason3, tabLandBackCloseReason4, tabLandBackCloseReason5};
        $VALUES = tabLandBackCloseReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabLandBackCloseReasonArr);
    }

    public static TabLandBackCloseReason valueOf(String str) {
        return (TabLandBackCloseReason) Enum.valueOf(TabLandBackCloseReason.class, str);
    }

    public TabLandBackCloseReason(String str, int i, String str2) {
        this.desc = str2;
    }
}
