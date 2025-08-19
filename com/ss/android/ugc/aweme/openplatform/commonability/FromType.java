package com.ss.android.ugc.aweme.openplatform.commonability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class FromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FromType[] $VALUES;
    public static final FromType JSB;
    public static final FromType SDK;
    public static final FromType Schema;
    public static final FromType SchemaInner;

    public static EnumEntries<FromType> getEntries() {
        return $ENTRIES;
    }

    public static FromType[] values() {
        return (FromType[]) $VALUES.clone();
    }

    static {
        FromType fromType = new FromType("SDK", 0);
        SDK = fromType;
        FromType fromType2 = new FromType("JSB", 1);
        JSB = fromType2;
        FromType fromType3 = new FromType("Schema", 2);
        Schema = fromType3;
        FromType fromType4 = new FromType("SchemaInner", 3);
        SchemaInner = fromType4;
        FromType[] fromTypeArr = {fromType, fromType2, fromType3, fromType4};
        $VALUES = fromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fromTypeArr);
    }

    public static FromType valueOf(String str) {
        return (FromType) Enum.valueOf(FromType.class, str);
    }

    public FromType(String str, int i) {
    }
}
