package com.ss.android.ugc.aweme.discover.commodity.hint;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class BorderStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BorderStatus[] $VALUES;
    public static final BorderStatus END;
    public static final BorderStatus FULL;
    public static final BorderStatus MIDDLE;
    public static final BorderStatus START;

    public static EnumEntries<BorderStatus> getEntries() {
        return $ENTRIES;
    }

    public static BorderStatus[] values() {
        return (BorderStatus[]) $VALUES.clone();
    }

    static {
        BorderStatus borderStatus = new BorderStatus("START", 0);
        START = borderStatus;
        BorderStatus borderStatus2 = new BorderStatus("MIDDLE", 1);
        MIDDLE = borderStatus2;
        BorderStatus borderStatus3 = new BorderStatus("END", 2);
        END = borderStatus3;
        BorderStatus borderStatus4 = new BorderStatus("FULL", 3);
        FULL = borderStatus4;
        BorderStatus[] borderStatusArr = {borderStatus, borderStatus2, borderStatus3, borderStatus4};
        $VALUES = borderStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(borderStatusArr);
    }

    public static BorderStatus valueOf(String str) {
        return (BorderStatus) Enum.valueOf(BorderStatus.class, str);
    }

    public BorderStatus(String str, int i) {
    }
}
