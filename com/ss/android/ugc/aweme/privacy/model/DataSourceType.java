package com.ss.android.ugc.aweme.privacy.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class DataSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataSourceType[] $VALUES;
    public static final DataSourceType CloseFriends;
    public static final DataSourceType Friends;
    public static final DataSourceType FriendsWithoutCanNotSeeMe;
    public static final DataSourceType MateWithoutCanNotSeeDaily;

    public static EnumEntries<DataSourceType> getEntries() {
        return $ENTRIES;
    }

    public static DataSourceType[] values() {
        return (DataSourceType[]) $VALUES.clone();
    }

    static {
        DataSourceType dataSourceType = new DataSourceType("Friends", 0);
        Friends = dataSourceType;
        DataSourceType dataSourceType2 = new DataSourceType("FriendsWithoutCanNotSeeMe", 1);
        FriendsWithoutCanNotSeeMe = dataSourceType2;
        DataSourceType dataSourceType3 = new DataSourceType("CloseFriends", 2);
        CloseFriends = dataSourceType3;
        DataSourceType dataSourceType4 = new DataSourceType("MateWithoutCanNotSeeDaily", 3);
        MateWithoutCanNotSeeDaily = dataSourceType4;
        DataSourceType[] dataSourceTypeArr = {dataSourceType, dataSourceType2, dataSourceType3, dataSourceType4};
        $VALUES = dataSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataSourceTypeArr);
    }

    public static DataSourceType valueOf(String str) {
        return (DataSourceType) Enum.valueOf(DataSourceType.class, str);
    }

    public DataSourceType(String str, int i) {
    }
}
