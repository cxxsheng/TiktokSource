package com.bytedance.android.shopping.feed.fullproductinflow.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ClickProductPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClickProductPosition[] $VALUES;
    public static final ClickProductPosition CLICK_AREA_BLANK;
    public static final ClickProductPosition CLICK_AREA_BUTTON;
    public static final ClickProductPosition CLICK_AREA_PIC;
    public final String position;

    public static EnumEntries<ClickProductPosition> getEntries() {
        return $ENTRIES;
    }

    public final String getPosition() {
        return this.position;
    }

    public static ClickProductPosition[] values() {
        return (ClickProductPosition[]) $VALUES.clone();
    }

    static {
        ClickProductPosition clickProductPosition = new ClickProductPosition("CLICK_AREA_BUTTON", 0, "button");
        CLICK_AREA_BUTTON = clickProductPosition;
        ClickProductPosition clickProductPosition2 = new ClickProductPosition("CLICK_AREA_PIC", 1, "pic");
        CLICK_AREA_PIC = clickProductPosition2;
        ClickProductPosition clickProductPosition3 = new ClickProductPosition("CLICK_AREA_BLANK", 2, "blank");
        CLICK_AREA_BLANK = clickProductPosition3;
        ClickProductPosition[] clickProductPositionArr = {clickProductPosition, clickProductPosition2, clickProductPosition3};
        $VALUES = clickProductPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clickProductPositionArr);
    }

    public static ClickProductPosition valueOf(String str) {
        return (ClickProductPosition) Enum.valueOf(ClickProductPosition.class, str);
    }

    public ClickProductPosition(String str, int i, String str2) {
        this.position = str2;
    }
}
