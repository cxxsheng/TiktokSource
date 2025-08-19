package com.bytedance.android.livesdkapi.depend.model.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class DslTypeInt {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DslTypeInt[] $VALUES;
    public static final DslTypeInt DslTypeLynx;
    public static final DslTypeInt DslTypeLynxAir;
    public static final DslTypeInt DslTypeSchema;
    public static final DslTypeInt DslTypeSlice;
    public static final DslTypeInt DslTypeUndefined;
    public final long value;

    public static EnumEntries<DslTypeInt> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static DslTypeInt[] values() {
        return (DslTypeInt[]) $VALUES.clone();
    }

    static {
        DslTypeInt dslTypeInt = new DslTypeInt("DslTypeUndefined", 0, 0L);
        DslTypeUndefined = dslTypeInt;
        DslTypeInt dslTypeInt2 = new DslTypeInt("DslTypeSlice", 1, 1L);
        DslTypeSlice = dslTypeInt2;
        DslTypeInt dslTypeInt3 = new DslTypeInt("DslTypeLynxAir", 2, 2L);
        DslTypeLynxAir = dslTypeInt3;
        DslTypeInt dslTypeInt4 = new DslTypeInt("DslTypeLynx", 3, 3L);
        DslTypeLynx = dslTypeInt4;
        DslTypeInt dslTypeInt5 = new DslTypeInt("DslTypeSchema", 4, 4L);
        DslTypeSchema = dslTypeInt5;
        DslTypeInt[] dslTypeIntArr = {dslTypeInt, dslTypeInt2, dslTypeInt3, dslTypeInt4, dslTypeInt5};
        $VALUES = dslTypeIntArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dslTypeIntArr);
    }

    public static DslTypeInt valueOf(String str) {
        return (DslTypeInt) Enum.valueOf(DslTypeInt.class, str);
    }

    public DslTypeInt(String str, int i, long j) {
        this.value = j;
    }
}
