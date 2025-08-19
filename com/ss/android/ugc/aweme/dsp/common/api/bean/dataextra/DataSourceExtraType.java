package com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class DataSourceExtraType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataSourceExtraType[] $VALUES;
    public static final DataSourceExtraType RISK;
    public final int type = 1;

    public static EnumEntries<DataSourceExtraType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static DataSourceExtraType[] values() {
        return (DataSourceExtraType[]) $VALUES.clone();
    }

    static {
        DataSourceExtraType dataSourceExtraType = new DataSourceExtraType();
        RISK = dataSourceExtraType;
        DataSourceExtraType[] dataSourceExtraTypeArr = {dataSourceExtraType};
        $VALUES = dataSourceExtraTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataSourceExtraTypeArr);
    }

    public static DataSourceExtraType valueOf(String str) {
        return (DataSourceExtraType) Enum.valueOf(DataSourceExtraType.class, str);
    }
}
