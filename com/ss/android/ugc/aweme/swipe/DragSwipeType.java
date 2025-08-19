package com.ss.android.ugc.aweme.swipe;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class DragSwipeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DragSwipeType[] $VALUES;
    public static final DragSwipeType SLIDE;
    public static final DragSwipeType ZOOM;

    public static EnumEntries<DragSwipeType> getEntries() {
        return $ENTRIES;
    }

    public static DragSwipeType[] values() {
        return (DragSwipeType[]) $VALUES.clone();
    }

    static {
        DragSwipeType dragSwipeType = new DragSwipeType("SLIDE", 0);
        SLIDE = dragSwipeType;
        DragSwipeType dragSwipeType2 = new DragSwipeType("ZOOM", 1);
        ZOOM = dragSwipeType2;
        DragSwipeType[] dragSwipeTypeArr = {dragSwipeType, dragSwipeType2};
        $VALUES = dragSwipeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dragSwipeTypeArr);
    }

    public static DragSwipeType valueOf(String str) {
        return (DragSwipeType) Enum.valueOf(DragSwipeType.class, str);
    }

    public DragSwipeType(String str, int i) {
    }
}
