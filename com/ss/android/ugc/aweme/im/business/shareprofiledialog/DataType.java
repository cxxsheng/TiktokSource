package com.ss.android.ugc.aweme.im.business.shareprofiledialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class DataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataType[] $VALUES;
    public static final DataType FOLLOW;
    public static final DataType SEARCH;
    public final String title;

    public static EnumEntries<DataType> getEntries() {
        return $ENTRIES;
    }

    public final String getTitle() {
        return this.title;
    }

    public static DataType[] values() {
        return (DataType[]) $VALUES.clone();
    }

    static {
        DataType dataType = new DataType("FOLLOW", 0, "关注");
        FOLLOW = dataType;
        DataType dataType2 = new DataType("SEARCH", 1, "搜索");
        SEARCH = dataType2;
        DataType[] dataTypeArr = {dataType, dataType2};
        $VALUES = dataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
    }

    public static DataType valueOf(String str) {
        return (DataType) Enum.valueOf(DataType.class, str);
    }

    public DataType(String str, int i, String str2) {
        this.title = str2;
    }
}
