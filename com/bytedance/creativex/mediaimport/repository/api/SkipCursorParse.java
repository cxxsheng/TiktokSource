package com.bytedance.creativex.mediaimport.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SkipCursorParse {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkipCursorParse[] $VALUES;
    public static final SkipCursorParse ERROR_CODE_1;
    public static final SkipCursorParse ERROR_CODE_2;
    public final int value;

    public static EnumEntries<SkipCursorParse> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SkipCursorParse[] values() {
        return (SkipCursorParse[]) $VALUES.clone();
    }

    static {
        SkipCursorParse skipCursorParse = new SkipCursorParse("ERROR_CODE_1", 0, 1);
        ERROR_CODE_1 = skipCursorParse;
        SkipCursorParse skipCursorParse2 = new SkipCursorParse("ERROR_CODE_2", 1, 2);
        ERROR_CODE_2 = skipCursorParse2;
        SkipCursorParse[] skipCursorParseArr = {skipCursorParse, skipCursorParse2};
        $VALUES = skipCursorParseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skipCursorParseArr);
    }

    public static SkipCursorParse valueOf(String str) {
        return (SkipCursorParse) Enum.valueOf(SkipCursorParse.class, str);
    }

    public SkipCursorParse(String str, int i, int i2) {
        this.value = i2;
    }
}
