package com.bytedance.android.shopping.store.mall.follows.apidata;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class XReadableType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XReadableType[] $VALUES;
    public static final XReadableType Null = new XReadableType("Null", 0);
    public static final XReadableType Boolean = new XReadableType("Boolean", 1);
    public static final XReadableType Number = new XReadableType("Number", 2);
    public static final XReadableType Int = new XReadableType("Int", 3);
    public static final XReadableType String = new XReadableType("String", 4);
    public static final XReadableType Map = new XReadableType("Map", 5);
    public static final XReadableType Array = new XReadableType("Array", 6);
    public static final XReadableType Long = new XReadableType("Long", 7);

    public static final /* synthetic */ XReadableType[] $values() {
        return new XReadableType[]{Null, Boolean, Number, Int, String, Map, Array, Long};
    }

    public static EnumEntries<XReadableType> getEntries() {
        return $ENTRIES;
    }

    public static XReadableType[] values() {
        return (XReadableType[]) $VALUES.clone();
    }

    static {
        XReadableType[] xReadableTypeArr$values = $values();
        $VALUES = xReadableTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(xReadableTypeArr$values);
    }

    public static XReadableType valueOf(String str) {
        return (XReadableType) Enum.valueOf(XReadableType.class, str);
    }

    public XReadableType(String str, int i) {
    }
}
