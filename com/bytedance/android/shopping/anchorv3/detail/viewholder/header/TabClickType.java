package com.bytedance.android.shopping.anchorv3.detail.viewholder.header;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class TabClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabClickType[] $VALUES;
    public static final TabClickType TYPE_CLICK;
    public static final TabClickType TYPE_DRAW;
    public static final TabClickType TYPE_EXPAND;
    public final String type;

    public static EnumEntries<TabClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TabClickType[] values() {
        return (TabClickType[]) $VALUES.clone();
    }

    static {
        TabClickType tabClickType = new TabClickType("TYPE_DRAW", 0, "draw");
        TYPE_DRAW = tabClickType;
        TabClickType tabClickType2 = new TabClickType("TYPE_CLICK", 1, "click");
        TYPE_CLICK = tabClickType2;
        TabClickType tabClickType3 = new TabClickType("TYPE_EXPAND", 2, "expand");
        TYPE_EXPAND = tabClickType3;
        TabClickType[] tabClickTypeArr = {tabClickType, tabClickType2, tabClickType3};
        $VALUES = tabClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabClickTypeArr);
    }

    public static TabClickType valueOf(String str) {
        return (TabClickType) Enum.valueOf(TabClickType.class, str);
    }

    public TabClickType(String str, int i, String str2) {
        this.type = str2;
    }
}
