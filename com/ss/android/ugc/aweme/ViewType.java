package com.ss.android.ugc.aweme;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewType[] $VALUES;
    public static final ViewType BACKGROUND;
    public static final ViewType CLOSE_BTN;
    public static final ViewType CONFIRM_BTN;
    public static final ViewType MAIN;
    public static final ViewType RED_PACKET_CONTENT;
    public static final ViewType ROOT;

    public static EnumEntries<ViewType> getEntries() {
        return $ENTRIES;
    }

    public static ViewType[] values() {
        return (ViewType[]) $VALUES.clone();
    }

    static {
        ViewType viewType = new ViewType("MAIN", 0);
        MAIN = viewType;
        ViewType viewType2 = new ViewType("CONFIRM_BTN", 1);
        CONFIRM_BTN = viewType2;
        ViewType viewType3 = new ViewType("CLOSE_BTN", 2);
        CLOSE_BTN = viewType3;
        ViewType viewType4 = new ViewType("BACKGROUND", 3);
        BACKGROUND = viewType4;
        ViewType viewType5 = new ViewType("ROOT", 4);
        ROOT = viewType5;
        ViewType viewType6 = new ViewType("RED_PACKET_CONTENT", 5);
        RED_PACKET_CONTENT = viewType6;
        ViewType[] viewTypeArr = {viewType, viewType2, viewType3, viewType4, viewType5, viewType6};
        $VALUES = viewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewTypeArr);
    }

    public static ViewType valueOf(String str) {
        return (ViewType) Enum.valueOf(ViewType.class, str);
    }

    public ViewType(String str, int i) {
    }
}
