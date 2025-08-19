package com.bytedance.gamecp.cloudgame_impl.hybrid;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CGExceptionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CGExceptionType[] $VALUES;
    public static final CGExceptionType FORCE_STOP;
    public static final CGExceptionType LOST_CONNECTION;
    public final int value;

    public static EnumEntries<CGExceptionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CGExceptionType[] values() {
        return (CGExceptionType[]) $VALUES.clone();
    }

    static {
        CGExceptionType cGExceptionType = new CGExceptionType("LOST_CONNECTION", 0, 0);
        LOST_CONNECTION = cGExceptionType;
        CGExceptionType cGExceptionType2 = new CGExceptionType("FORCE_STOP", 1, 1);
        FORCE_STOP = cGExceptionType2;
        CGExceptionType[] cGExceptionTypeArr = {cGExceptionType, cGExceptionType2};
        $VALUES = cGExceptionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cGExceptionTypeArr);
    }

    public static CGExceptionType valueOf(String str) {
        return (CGExceptionType) Enum.valueOf(CGExceptionType.class, str);
    }

    public CGExceptionType(String str, int i, int i2) {
        this.value = i2;
    }
}
