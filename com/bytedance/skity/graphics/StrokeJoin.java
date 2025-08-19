package com.bytedance.skity.graphics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class StrokeJoin {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrokeJoin[] $VALUES;
    public static final StrokeJoin Bevel;
    public static final StrokeJoin Miter;
    public static final StrokeJoin Round;

    public static EnumEntries<StrokeJoin> getEntries() {
        return $ENTRIES;
    }

    public static StrokeJoin[] values() {
        return (StrokeJoin[]) $VALUES.clone();
    }

    static {
        StrokeJoin strokeJoin = new StrokeJoin("Miter", 0);
        Miter = strokeJoin;
        StrokeJoin strokeJoin2 = new StrokeJoin("Round", 1);
        Round = strokeJoin2;
        StrokeJoin strokeJoin3 = new StrokeJoin("Bevel", 2);
        Bevel = strokeJoin3;
        StrokeJoin[] strokeJoinArr = {strokeJoin, strokeJoin2, strokeJoin3};
        $VALUES = strokeJoinArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strokeJoinArr);
    }

    public static StrokeJoin valueOf(String str) {
        return (StrokeJoin) Enum.valueOf(StrokeJoin.class, str);
    }

    public StrokeJoin(String str, int i) {
    }
}
