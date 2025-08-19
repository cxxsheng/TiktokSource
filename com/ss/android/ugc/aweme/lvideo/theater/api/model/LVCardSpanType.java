package com.ss.android.ugc.aweme.lvideo.theater.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LVCardSpanType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LVCardSpanType[] $VALUES;
    public static final LVCardSpanType FULL_SPAN;
    public static final LVCardSpanType SINGLE_SPAN;

    public static EnumEntries<LVCardSpanType> getEntries() {
        return $ENTRIES;
    }

    public static LVCardSpanType[] values() {
        return (LVCardSpanType[]) $VALUES.clone();
    }

    static {
        LVCardSpanType lVCardSpanType = new LVCardSpanType("FULL_SPAN", 0);
        FULL_SPAN = lVCardSpanType;
        LVCardSpanType lVCardSpanType2 = new LVCardSpanType("SINGLE_SPAN", 1);
        SINGLE_SPAN = lVCardSpanType2;
        LVCardSpanType[] lVCardSpanTypeArr = {lVCardSpanType, lVCardSpanType2};
        $VALUES = lVCardSpanTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lVCardSpanTypeArr);
    }

    public static LVCardSpanType valueOf(String str) {
        return (LVCardSpanType) Enum.valueOf(LVCardSpanType.class, str);
    }

    public LVCardSpanType(String str, int i) {
    }
}
