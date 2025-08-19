package com.bytedance.android.livesdk.vscore_impl.component.tabs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class TabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabType[] $VALUES;
    public static final TabType IS_WEB_TAB;
    public static final TabType IS_WIDGET_TAB;
    public static final TabType NONE;

    public static EnumEntries<TabType> getEntries() {
        return $ENTRIES;
    }

    public static TabType[] values() {
        return (TabType[]) $VALUES.clone();
    }

    static {
        TabType tabType = new TabType("IS_WIDGET_TAB", 0);
        IS_WIDGET_TAB = tabType;
        TabType tabType2 = new TabType("IS_WEB_TAB", 1);
        IS_WEB_TAB = tabType2;
        TabType tabType3 = new TabType("NONE", 2);
        NONE = tabType3;
        TabType[] tabTypeArr = {tabType, tabType2, tabType3};
        $VALUES = tabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabTypeArr);
    }

    public static TabType valueOf(String str) {
        return (TabType) Enum.valueOf(TabType.class, str);
    }

    public TabType(String str, int i) {
    }
}
