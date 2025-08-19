package com.ss.android.ugc.aweme.profile.interfaces;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class WeakItemDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WeakItemDataType[] $VALUES;
    public static final WeakItemDataType ALL;
    public static final WeakItemDataType NONE;
    public static final WeakItemDataType NOTICE;
    public static final WeakItemDataType POST_REACH;
    public static final WeakItemDataType RECORD;
    public final int value;

    public static EnumEntries<WeakItemDataType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static WeakItemDataType[] values() {
        return (WeakItemDataType[]) $VALUES.clone();
    }

    static {
        WeakItemDataType weakItemDataType = new WeakItemDataType("NONE", 0, 0);
        NONE = weakItemDataType;
        WeakItemDataType weakItemDataType2 = new WeakItemDataType("RECORD", 1, 1);
        RECORD = weakItemDataType2;
        WeakItemDataType weakItemDataType3 = new WeakItemDataType("POST_REACH", 2, 2);
        POST_REACH = weakItemDataType3;
        WeakItemDataType weakItemDataType4 = new WeakItemDataType("NOTICE", 3, 4);
        NOTICE = weakItemDataType4;
        WeakItemDataType weakItemDataType5 = new WeakItemDataType("ALL", 4, 32768);
        ALL = weakItemDataType5;
        WeakItemDataType[] weakItemDataTypeArr = {weakItemDataType, weakItemDataType2, weakItemDataType3, weakItemDataType4, weakItemDataType5};
        $VALUES = weakItemDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(weakItemDataTypeArr);
    }

    public static WeakItemDataType valueOf(String str) {
        return (WeakItemDataType) Enum.valueOf(WeakItemDataType.class, str);
    }

    public WeakItemDataType(String str, int i, int i2) {
        this.value = i2;
    }
}
