package com.bytedance.android.shopping.commentv3.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class DataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataType[] $VALUES;
    public static final DataType MIX;
    public static final DataType PRODUCT;
    public static final DataType SIMILAR;
    public final int type;

    public static EnumEntries<DataType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DataType[] values() {
        return (DataType[]) $VALUES.clone();
    }

    static {
        DataType dataType = new DataType("PRODUCT", 0, 0);
        PRODUCT = dataType;
        DataType dataType2 = new DataType("SIMILAR", 1, 1);
        SIMILAR = dataType2;
        DataType dataType3 = new DataType("MIX", 2, 2);
        MIX = dataType3;
        DataType[] dataTypeArr = {dataType, dataType2, dataType3};
        $VALUES = dataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
    }

    public static DataType valueOf(String str) {
        return (DataType) Enum.valueOf(DataType.class, str);
    }

    public DataType(String str, int i, int i2) {
        this.type = i2;
    }
}
