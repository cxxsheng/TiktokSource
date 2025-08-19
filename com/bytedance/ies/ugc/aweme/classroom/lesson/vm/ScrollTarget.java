package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class ScrollTarget {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollTarget[] $VALUES;
    public static final ScrollTarget CENTER;
    public static final ScrollTarget TOP_NEXT;
    public static final ScrollTarget TOP_SELF;

    public static EnumEntries<ScrollTarget> getEntries() {
        return $ENTRIES;
    }

    public static ScrollTarget[] values() {
        return (ScrollTarget[]) $VALUES.clone();
    }

    static {
        ScrollTarget scrollTarget = new ScrollTarget("CENTER", 0);
        CENTER = scrollTarget;
        ScrollTarget scrollTarget2 = new ScrollTarget("TOP_NEXT", 1);
        TOP_NEXT = scrollTarget2;
        ScrollTarget scrollTarget3 = new ScrollTarget("TOP_SELF", 2);
        TOP_SELF = scrollTarget3;
        ScrollTarget[] scrollTargetArr = {scrollTarget, scrollTarget2, scrollTarget3};
        $VALUES = scrollTargetArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollTargetArr);
    }

    public static ScrollTarget valueOf(String str) {
        return (ScrollTarget) Enum.valueOf(ScrollTarget.class, str);
    }

    public ScrollTarget(String str, int i) {
    }
}
