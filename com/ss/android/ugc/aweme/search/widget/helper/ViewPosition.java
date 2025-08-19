package com.ss.android.ugc.aweme.search.widget.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class ViewPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewPosition[] $VALUES;
    public static final ViewPosition BOTTOM_TOOL_LEFT;
    public static final ViewPosition BOTTOM_TOOL_MID;
    public static final ViewPosition BOTTOM_TOOL_RIGHT;
    public static final ViewPosition BOTTOM_TOOL_SMART_LEFT;
    public static final ViewPosition BOTTOM_TOOL_SMART_RIGHT;
    public static final ViewPosition HOT;
    public static final ViewPosition LEFT_WORD;
    public static final ViewPosition MESSAGE;
    public static final ViewPosition RIGHT_WORD;
    public static final ViewPosition SCAN;
    public static final ViewPosition SETTING;
    public static final ViewPosition TOP_WORD;
    public int pos;

    public static EnumEntries<ViewPosition> getEntries() {
        return $ENTRIES;
    }

    public final int getPos() {
        return this.pos;
    }

    public static ViewPosition[] values() {
        return (ViewPosition[]) $VALUES.clone();
    }

    static {
        ViewPosition viewPosition = new ViewPosition("TOP_WORD", 0, 0);
        TOP_WORD = viewPosition;
        ViewPosition viewPosition2 = new ViewPosition("LEFT_WORD", 1, 1);
        LEFT_WORD = viewPosition2;
        ViewPosition viewPosition3 = new ViewPosition("RIGHT_WORD", 2, 2);
        RIGHT_WORD = viewPosition3;
        ViewPosition viewPosition4 = new ViewPosition("HOT", 3, 3);
        HOT = viewPosition4;
        ViewPosition viewPosition5 = new ViewPosition("SCAN", 4, 4);
        SCAN = viewPosition5;
        ViewPosition viewPosition6 = new ViewPosition("MESSAGE", 5, 5);
        MESSAGE = viewPosition6;
        ViewPosition viewPosition7 = new ViewPosition("SETTING", 6, 6);
        SETTING = viewPosition7;
        ViewPosition viewPosition8 = new ViewPosition("BOTTOM_TOOL_LEFT", 7, 10);
        BOTTOM_TOOL_LEFT = viewPosition8;
        ViewPosition viewPosition9 = new ViewPosition("BOTTOM_TOOL_MID", 8, 11);
        BOTTOM_TOOL_MID = viewPosition9;
        ViewPosition viewPosition10 = new ViewPosition("BOTTOM_TOOL_RIGHT", 9, 12);
        BOTTOM_TOOL_RIGHT = viewPosition10;
        ViewPosition viewPosition11 = new ViewPosition("BOTTOM_TOOL_SMART_LEFT", 10, 20);
        BOTTOM_TOOL_SMART_LEFT = viewPosition11;
        ViewPosition viewPosition12 = new ViewPosition("BOTTOM_TOOL_SMART_RIGHT", 11, 21);
        BOTTOM_TOOL_SMART_RIGHT = viewPosition12;
        ViewPosition[] viewPositionArr = {viewPosition, viewPosition2, viewPosition3, viewPosition4, viewPosition5, viewPosition6, viewPosition7, viewPosition8, viewPosition9, viewPosition10, viewPosition11, viewPosition12};
        $VALUES = viewPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewPositionArr);
    }

    public final void setPos(int i) {
        this.pos = i;
    }

    public static ViewPosition valueOf(String str) {
        return (ViewPosition) Enum.valueOf(ViewPosition.class, str);
    }

    public ViewPosition(String str, int i, int i2) {
        this.pos = i2;
    }
}
