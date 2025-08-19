package com.ss.android.ugc.aweme.feed.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class DragEndStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DragEndStatus[] $VALUES;
    public static final DragEndStatus DEFAULT;
    public static final DragEndStatus REAL_LEFT_SLIDE;
    public static final DragEndStatus REAL_RIGHT_SLIDE;
    public static final DragEndStatus START_LEFT_SLIDE;

    public static EnumEntries<DragEndStatus> getEntries() {
        return $ENTRIES;
    }

    public static DragEndStatus[] values() {
        return (DragEndStatus[]) $VALUES.clone();
    }

    static {
        DragEndStatus dragEndStatus = new DragEndStatus("DEFAULT", 0);
        DEFAULT = dragEndStatus;
        DragEndStatus dragEndStatus2 = new DragEndStatus("START_LEFT_SLIDE", 1);
        START_LEFT_SLIDE = dragEndStatus2;
        DragEndStatus dragEndStatus3 = new DragEndStatus("REAL_LEFT_SLIDE", 2);
        REAL_LEFT_SLIDE = dragEndStatus3;
        DragEndStatus dragEndStatus4 = new DragEndStatus("REAL_RIGHT_SLIDE", 3);
        REAL_RIGHT_SLIDE = dragEndStatus4;
        DragEndStatus[] dragEndStatusArr = {dragEndStatus, dragEndStatus2, dragEndStatus3, dragEndStatus4};
        $VALUES = dragEndStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dragEndStatusArr);
    }

    public static DragEndStatus valueOf(String str) {
        return (DragEndStatus) Enum.valueOf(DragEndStatus.class, str);
    }

    public DragEndStatus(String str, int i) {
    }
}
