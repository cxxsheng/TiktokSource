package com.bytedance.ies.security.lancet.lynx;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class DescType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DescType[] $VALUES;
    public static final DescType VOID = new DescType("VOID", 0);
    public static final DescType OBJECT = new DescType("OBJECT", 1);
    public static final DescType ARRAY = new DescType("ARRAY", 2);

    /* renamed from: int, reason: not valid java name */
    public static final DescType f16int = new DescType("int", 3);
    public static final DescType bool = new DescType("bool", 4);

    /* renamed from: char, reason: not valid java name */
    public static final DescType f13char = new DescType("char", 5);

    /* renamed from: short, reason: not valid java name */
    public static final DescType f18short = new DescType("short", 6);

    /* renamed from: float, reason: not valid java name */
    public static final DescType f15float = new DescType("float", 7);

    /* renamed from: long, reason: not valid java name */
    public static final DescType f17long = new DescType("long", 8);

    /* renamed from: double, reason: not valid java name */
    public static final DescType f14double = new DescType("double", 9);

    /* renamed from: byte, reason: not valid java name */
    public static final DescType f12byte = new DescType("byte", 10);
    public static final DescType INT = new DescType("INT", 11);
    public static final DescType BOOL = new DescType("BOOL", 12);
    public static final DescType CHAR = new DescType("CHAR", 13);
    public static final DescType SHORT = new DescType("SHORT", 14);
    public static final DescType FLOAT = new DescType("FLOAT", 15);
    public static final DescType LONG = new DescType("LONG", 16);
    public static final DescType DOUBLE = new DescType("DOUBLE", 17);
    public static final DescType BYTE = new DescType("BYTE", 18);
    public static final DescType STRING = new DescType("STRING", 19);
    public static final DescType WRITABLE_MAP = new DescType("WRITABLE_MAP", 20);
    public static final DescType WRITABLE_ARRAY = new DescType("WRITABLE_ARRAY", 21);
    public static final DescType DYNAMIC = new DescType("DYNAMIC", 22);
    public static final DescType READABLE_MAP = new DescType("READABLE_MAP", 23);
    public static final DescType READABLE_ARRAY = new DescType("READABLE_ARRAY", 24);
    public static final DescType PROMISE = new DescType("PROMISE", 25);
    public static final DescType CALLBACK = new DescType("CALLBACK", 26);
    public static final DescType BYTE_ARRAY = new DescType("BYTE_ARRAY", 27);

    public static final /* synthetic */ DescType[] $values() {
        return new DescType[]{VOID, OBJECT, ARRAY, f16int, bool, f13char, f18short, f15float, f17long, f14double, f12byte, INT, BOOL, CHAR, SHORT, FLOAT, LONG, DOUBLE, BYTE, STRING, WRITABLE_MAP, WRITABLE_ARRAY, DYNAMIC, READABLE_MAP, READABLE_ARRAY, PROMISE, CALLBACK, BYTE_ARRAY};
    }

    public static EnumEntries<DescType> getEntries() {
        return $ENTRIES;
    }

    public static DescType[] values() {
        return (DescType[]) $VALUES.clone();
    }

    static {
        DescType[] descTypeArr$values = $values();
        $VALUES = descTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(descTypeArr$values);
    }

    public static DescType valueOf(String str) {
        return (DescType) Enum.valueOf(DescType.class, str);
    }

    public DescType(String str, int i) {
    }
}
