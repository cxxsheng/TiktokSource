package com.ss.android.ugc.aweme.feed.mask.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CheckType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckType[] $VALUES;
    public static final CheckType COLLAPSE;
    public static final CheckType EXPAND;
    public static final CheckType INIT;
    public static final CheckType OBTAIN;
    public static final CheckType RENDER;
    public static final CheckType SELECTED;

    public static EnumEntries<CheckType> getEntries() {
        return $ENTRIES;
    }

    public static CheckType[] values() {
        return (CheckType[]) $VALUES.clone();
    }

    static {
        CheckType checkType = new CheckType("INIT", 0);
        INIT = checkType;
        CheckType checkType2 = new CheckType("RENDER", 1);
        RENDER = checkType2;
        CheckType checkType3 = new CheckType("EXPAND", 2);
        EXPAND = checkType3;
        CheckType checkType4 = new CheckType("COLLAPSE", 3);
        COLLAPSE = checkType4;
        CheckType checkType5 = new CheckType("SELECTED", 4);
        SELECTED = checkType5;
        CheckType checkType6 = new CheckType("OBTAIN", 5);
        OBTAIN = checkType6;
        CheckType[] checkTypeArr = {checkType, checkType2, checkType3, checkType4, checkType5, checkType6};
        $VALUES = checkTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkTypeArr);
    }

    public static CheckType valueOf(String str) {
        return (CheckType) Enum.valueOf(CheckType.class, str);
    }

    public CheckType(String str, int i) {
    }
}
