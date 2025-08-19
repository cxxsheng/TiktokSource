package com.ss.android.ugc.aweme.shortvideo.payment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SlideDragType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlideDragType[] $VALUES;
    public static final SlideDragType TYPE_SLIDE_LEFT;
    public static final SlideDragType TYPE_SLIDE_RIGHT;

    public static EnumEntries<SlideDragType> getEntries() {
        return $ENTRIES;
    }

    public static SlideDragType[] values() {
        return (SlideDragType[]) $VALUES.clone();
    }

    static {
        SlideDragType slideDragType = new SlideDragType("TYPE_SLIDE_LEFT", 0);
        TYPE_SLIDE_LEFT = slideDragType;
        SlideDragType slideDragType2 = new SlideDragType("TYPE_SLIDE_RIGHT", 1);
        TYPE_SLIDE_RIGHT = slideDragType2;
        SlideDragType[] slideDragTypeArr = {slideDragType, slideDragType2};
        $VALUES = slideDragTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slideDragTypeArr);
    }

    public static SlideDragType valueOf(String str) {
        return (SlideDragType) Enum.valueOf(SlideDragType.class, str);
    }

    public SlideDragType(String str, int i) {
    }
}
