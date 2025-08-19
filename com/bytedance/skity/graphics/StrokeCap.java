package com.bytedance.skity.graphics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class StrokeCap {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrokeCap[] $VALUES;
    public static final StrokeCap Butt;
    public static final StrokeCap Round;
    public static final StrokeCap Square;

    public static EnumEntries<StrokeCap> getEntries() {
        return $ENTRIES;
    }

    public static StrokeCap[] values() {
        return (StrokeCap[]) $VALUES.clone();
    }

    static {
        StrokeCap strokeCap = new StrokeCap("Butt", 0);
        Butt = strokeCap;
        StrokeCap strokeCap2 = new StrokeCap("Round", 1);
        Round = strokeCap2;
        StrokeCap strokeCap3 = new StrokeCap("Square", 2);
        Square = strokeCap3;
        StrokeCap[] strokeCapArr = {strokeCap, strokeCap2, strokeCap3};
        $VALUES = strokeCapArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strokeCapArr);
    }

    public static StrokeCap valueOf(String str) {
        return (StrokeCap) Enum.valueOf(StrokeCap.class, str);
    }

    public StrokeCap(String str, int i) {
    }
}
