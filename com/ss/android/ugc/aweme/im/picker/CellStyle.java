package com.ss.android.ugc.aweme.im.picker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CellStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CellStyle[] $VALUES;
    public static final CellStyle NORMAL;
    public static final CellStyle SMALL;

    public static EnumEntries<CellStyle> getEntries() {
        return $ENTRIES;
    }

    public static CellStyle[] values() {
        return (CellStyle[]) $VALUES.clone();
    }

    static {
        CellStyle cellStyle = new CellStyle("NORMAL", 0);
        NORMAL = cellStyle;
        CellStyle cellStyle2 = new CellStyle("SMALL", 1);
        SMALL = cellStyle2;
        CellStyle[] cellStyleArr = {cellStyle, cellStyle2};
        $VALUES = cellStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cellStyleArr);
    }

    public static CellStyle valueOf(String str) {
        return (CellStyle) Enum.valueOf(CellStyle.class, str);
    }

    public CellStyle(String str, int i) {
    }
}
