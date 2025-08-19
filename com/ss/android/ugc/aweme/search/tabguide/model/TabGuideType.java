package com.ss.android.ugc.aweme.search.tabguide.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class TabGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabGuideType[] $VALUES;
    public static final TabGuideType ALIENATION;
    public static final TabGuideType BUBBLE;
    public static final TabGuideType NONE;
    public static final TabGuideType NORMAL_DOT;
    public static final TabGuideType NUMBER_DOT;
    public static final TabGuideType TEXT_DOT;
    public int value;

    public static EnumEntries<TabGuideType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TabGuideType[] values() {
        return (TabGuideType[]) $VALUES.clone();
    }

    static {
        TabGuideType tabGuideType = new TabGuideType("NONE", 0, -1);
        NONE = tabGuideType;
        TabGuideType tabGuideType2 = new TabGuideType("NORMAL_DOT", 1, 0);
        NORMAL_DOT = tabGuideType2;
        TabGuideType tabGuideType3 = new TabGuideType("TEXT_DOT", 2, 1);
        TEXT_DOT = tabGuideType3;
        TabGuideType tabGuideType4 = new TabGuideType("NUMBER_DOT", 3, 2);
        NUMBER_DOT = tabGuideType4;
        TabGuideType tabGuideType5 = new TabGuideType("BUBBLE", 4, 3);
        BUBBLE = tabGuideType5;
        TabGuideType tabGuideType6 = new TabGuideType("ALIENATION", 5, 4);
        ALIENATION = tabGuideType6;
        TabGuideType[] tabGuideTypeArr = {tabGuideType, tabGuideType2, tabGuideType3, tabGuideType4, tabGuideType5, tabGuideType6};
        $VALUES = tabGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabGuideTypeArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static TabGuideType valueOf(String str) {
        return (TabGuideType) Enum.valueOf(TabGuideType.class, str);
    }

    public TabGuideType(String str, int i, int i2) {
        this.value = i2;
    }
}
