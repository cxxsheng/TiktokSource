package com.ss.android.ugc.aweme.search.widget.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewType[] $VALUES;
    public static final ViewType AI;
    public static final ViewType CARD;
    public static final ViewType GOLD;
    public static final ViewType HOT;
    public static final ViewType MESSAGE;
    public static final ViewType MID_PAGE;
    public static final ViewType RESULT_PAGE;
    public static final ViewType SCAN;
    public static final ViewType SEARCH;
    public static final ViewType SETTING;
    public static final ViewType Text;
    public static final ViewType VOICE;
    public int type;

    public static EnumEntries<ViewType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ViewType[] values() {
        return (ViewType[]) $VALUES.clone();
    }

    static {
        ViewType viewType = new ViewType("SEARCH", 0, 0);
        SEARCH = viewType;
        ViewType viewType2 = new ViewType("Text", 1, 1);
        Text = viewType2;
        ViewType viewType3 = new ViewType("SCAN", 2, 2);
        SCAN = viewType3;
        ViewType viewType4 = new ViewType("MESSAGE", 3, 3);
        MESSAGE = viewType4;
        ViewType viewType5 = new ViewType("GOLD", 4, 4);
        GOLD = viewType5;
        ViewType viewType6 = new ViewType("HOT", 5, 5);
        HOT = viewType6;
        ViewType viewType7 = new ViewType("VOICE", 6, 6);
        VOICE = viewType7;
        ViewType viewType8 = new ViewType("AI", 7, 7);
        AI = viewType8;
        ViewType viewType9 = new ViewType("CARD", 8, 8);
        CARD = viewType9;
        ViewType viewType10 = new ViewType("SETTING", 9, 9);
        SETTING = viewType10;
        ViewType viewType11 = new ViewType("MID_PAGE", 10, 10);
        MID_PAGE = viewType11;
        ViewType viewType12 = new ViewType("RESULT_PAGE", 11, 11);
        RESULT_PAGE = viewType12;
        ViewType[] viewTypeArr = {viewType, viewType2, viewType3, viewType4, viewType5, viewType6, viewType7, viewType8, viewType9, viewType10, viewType11, viewType12};
        $VALUES = viewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewTypeArr);
    }

    public final void setType(int i) {
        this.type = i;
    }

    public static ViewType valueOf(String str) {
        return (ViewType) Enum.valueOf(ViewType.class, str);
    }

    public ViewType(String str, int i, int i2) {
        this.type = i2;
    }
}
