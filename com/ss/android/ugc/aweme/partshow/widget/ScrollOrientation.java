package com.ss.android.ugc.aweme.partshow.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ScrollOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollOrientation[] $VALUES;
    public static final ScrollOrientation HORIZONTAL;
    public static final ScrollOrientation VERTICAL;

    public static EnumEntries<ScrollOrientation> getEntries() {
        return $ENTRIES;
    }

    public static ScrollOrientation[] values() {
        return (ScrollOrientation[]) $VALUES.clone();
    }

    static {
        ScrollOrientation scrollOrientation = new ScrollOrientation("VERTICAL", 0);
        VERTICAL = scrollOrientation;
        ScrollOrientation scrollOrientation2 = new ScrollOrientation("HORIZONTAL", 1);
        HORIZONTAL = scrollOrientation2;
        ScrollOrientation[] scrollOrientationArr = {scrollOrientation, scrollOrientation2};
        $VALUES = scrollOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollOrientationArr);
    }

    public static ScrollOrientation valueOf(String str) {
        return (ScrollOrientation) Enum.valueOf(ScrollOrientation.class, str);
    }

    public ScrollOrientation(String str, int i) {
    }
}
