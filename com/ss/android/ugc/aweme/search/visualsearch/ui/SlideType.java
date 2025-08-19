package com.ss.android.ugc.aweme.search.visualsearch.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SlideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SlideType[] $VALUES;
    public static final SlideType LEFT;
    public static final SlideType RIGHT;

    public static EnumEntries<SlideType> getEntries() {
        return $ENTRIES;
    }

    public static SlideType[] values() {
        return (SlideType[]) $VALUES.clone();
    }

    static {
        SlideType slideType = new SlideType("LEFT", 0);
        LEFT = slideType;
        SlideType slideType2 = new SlideType("RIGHT", 1);
        RIGHT = slideType2;
        SlideType[] slideTypeArr = {slideType, slideType2};
        $VALUES = slideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(slideTypeArr);
    }

    public static SlideType valueOf(String str) {
        return (SlideType) Enum.valueOf(SlideType.class, str);
    }

    public SlideType(String str, int i) {
    }
}
