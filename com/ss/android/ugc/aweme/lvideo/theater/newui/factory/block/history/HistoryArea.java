package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.history;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class HistoryArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HistoryArea[] $VALUES;
    public static final HistoryArea RIGHT_BUTTON;
    public static final HistoryArea TOP_ARROW;
    public final String value;

    public static EnumEntries<HistoryArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static HistoryArea[] values() {
        return (HistoryArea[]) $VALUES.clone();
    }

    static {
        HistoryArea historyArea = new HistoryArea("TOP_ARROW", 0, "arrow");
        TOP_ARROW = historyArea;
        HistoryArea historyArea2 = new HistoryArea("RIGHT_BUTTON", 1, "slide");
        RIGHT_BUTTON = historyArea2;
        HistoryArea[] historyAreaArr = {historyArea, historyArea2};
        $VALUES = historyAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(historyAreaArr);
    }

    public static HistoryArea valueOf(String str) {
        return (HistoryArea) Enum.valueOf(HistoryArea.class, str);
    }

    public HistoryArea(String str, int i, String str2) {
        this.value = str2;
    }
}
