package com.bytedance.android.shopping.api.sku;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PassThroughAppendType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PassThroughAppendType[] $VALUES;
    public static final PassThroughAppendType ADD;
    public static final PassThroughAppendType MERGE;
    public final int value;

    public static EnumEntries<PassThroughAppendType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PassThroughAppendType[] values() {
        return (PassThroughAppendType[]) $VALUES.clone();
    }

    static {
        PassThroughAppendType passThroughAppendType = new PassThroughAppendType("ADD", 0, 0);
        ADD = passThroughAppendType;
        PassThroughAppendType passThroughAppendType2 = new PassThroughAppendType("MERGE", 1, 1);
        MERGE = passThroughAppendType2;
        PassThroughAppendType[] passThroughAppendTypeArr = {passThroughAppendType, passThroughAppendType2};
        $VALUES = passThroughAppendTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(passThroughAppendTypeArr);
    }

    public static PassThroughAppendType valueOf(String str) {
        return (PassThroughAppendType) Enum.valueOf(PassThroughAppendType.class, str);
    }

    public PassThroughAppendType(String str, int i, int i2) {
        this.value = i2;
    }
}
