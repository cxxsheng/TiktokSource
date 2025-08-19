package com.bytedance.multi.rpc.annotation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FieldType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FieldType[] $VALUES;
    public static final FieldType BODY;
    public static final FieldType HEADER;
    public static final FieldType QUERY;

    public static EnumEntries<FieldType> getEntries() {
        return $ENTRIES;
    }

    public static FieldType[] values() {
        return (FieldType[]) $VALUES.clone();
    }

    static {
        FieldType fieldType = new FieldType("HEADER", 0);
        HEADER = fieldType;
        FieldType fieldType2 = new FieldType("QUERY", 1);
        QUERY = fieldType2;
        FieldType fieldType3 = new FieldType("BODY", 2);
        BODY = fieldType3;
        FieldType[] fieldTypeArr = {fieldType, fieldType2, fieldType3};
        $VALUES = fieldTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fieldTypeArr);
    }

    public static FieldType valueOf(String str) {
        return (FieldType) Enum.valueOf(FieldType.class, str);
    }

    public FieldType(String str, int i) {
    }
}
