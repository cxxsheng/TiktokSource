package com.ss.android.ugc.aweme.search.input.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LeftActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LeftActionType[] $VALUES;
    public static final LeftActionType CLOSE;
    public static final LeftActionType HIDE;
    public static final LeftActionType REFRESH;
    public static final LeftActionType STOP;

    public static EnumEntries<LeftActionType> getEntries() {
        return $ENTRIES;
    }

    public static LeftActionType[] values() {
        return (LeftActionType[]) $VALUES.clone();
    }

    static {
        LeftActionType leftActionType = new LeftActionType("HIDE", 0);
        HIDE = leftActionType;
        LeftActionType leftActionType2 = new LeftActionType("REFRESH", 1);
        REFRESH = leftActionType2;
        LeftActionType leftActionType3 = new LeftActionType("CLOSE", 2);
        CLOSE = leftActionType3;
        LeftActionType leftActionType4 = new LeftActionType("STOP", 3);
        STOP = leftActionType4;
        LeftActionType[] leftActionTypeArr = {leftActionType, leftActionType2, leftActionType3, leftActionType4};
        $VALUES = leftActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(leftActionTypeArr);
    }

    public static LeftActionType valueOf(String str) {
        return (LeftActionType) Enum.valueOf(LeftActionType.class, str);
    }

    public LeftActionType(String str, int i) {
    }
}
