package com.bytedance.android.shopping.anchorv4.voavhs.receivingnotice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class TabSelection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabSelection[] $VALUES;
    public static final TabSelection SELECTED;
    public static final TabSelection UNSELECTED;
    public final String value;

    public static EnumEntries<TabSelection> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TabSelection[] values() {
        return (TabSelection[]) $VALUES.clone();
    }

    static {
        TabSelection tabSelection = new TabSelection("SELECTED", 0, "selected");
        SELECTED = tabSelection;
        TabSelection tabSelection2 = new TabSelection("UNSELECTED", 1, "unselected");
        UNSELECTED = tabSelection2;
        TabSelection[] tabSelectionArr = {tabSelection, tabSelection2};
        $VALUES = tabSelectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabSelectionArr);
    }

    public static TabSelection valueOf(String str) {
        return (TabSelection) Enum.valueOf(TabSelection.class, str);
    }

    public TabSelection(String str, int i, String str2) {
        this.value = str2;
    }
}
