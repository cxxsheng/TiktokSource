package com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DataSourceItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataSourceItemType[] $VALUES;
    public static final DataSourceItemType OBJECT_AWEME;
    public static final DataSourceItemType OBJECT_MUSIC;
    public static final DataSourceItemType OBJECT_PICTURE;
    public static final DataSourceItemType OBJECT_TRACK;
    public static final DataSourceItemType OBJECT_VIDEO;
    public final int type;

    public static EnumEntries<DataSourceItemType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DataSourceItemType[] values() {
        return (DataSourceItemType[]) $VALUES.clone();
    }

    static {
        DataSourceItemType dataSourceItemType = new DataSourceItemType("OBJECT_PICTURE", 0, 1);
        OBJECT_PICTURE = dataSourceItemType;
        DataSourceItemType dataSourceItemType2 = new DataSourceItemType("OBJECT_AWEME", 1, 2);
        OBJECT_AWEME = dataSourceItemType2;
        DataSourceItemType dataSourceItemType3 = new DataSourceItemType("OBJECT_MUSIC", 2, 3);
        OBJECT_MUSIC = dataSourceItemType3;
        DataSourceItemType dataSourceItemType4 = new DataSourceItemType("OBJECT_TRACK", 3, 4);
        OBJECT_TRACK = dataSourceItemType4;
        DataSourceItemType dataSourceItemType5 = new DataSourceItemType("OBJECT_VIDEO", 4, 5);
        OBJECT_VIDEO = dataSourceItemType5;
        DataSourceItemType[] dataSourceItemTypeArr = {dataSourceItemType, dataSourceItemType2, dataSourceItemType3, dataSourceItemType4, dataSourceItemType5};
        $VALUES = dataSourceItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataSourceItemTypeArr);
    }

    public static DataSourceItemType valueOf(String str) {
        return (DataSourceItemType) Enum.valueOf(DataSourceItemType.class, str);
    }

    public DataSourceItemType(String str, int i, int i2) {
        this.type = i2;
    }
}
