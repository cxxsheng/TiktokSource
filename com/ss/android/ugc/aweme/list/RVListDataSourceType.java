package com.ss.android.ugc.aweme.list;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RVListDataSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RVListDataSourceType[] $VALUES;
    public static final RVListDataSourceType AUTHOR;
    public static final RVListDataSourceType RECOMMEND;
    public static final RVListDataSourceType SEARCH_WORD;

    public static EnumEntries<RVListDataSourceType> getEntries() {
        return $ENTRIES;
    }

    public static RVListDataSourceType[] values() {
        return (RVListDataSourceType[]) $VALUES.clone();
    }

    static {
        RVListDataSourceType rVListDataSourceType = new RVListDataSourceType("RECOMMEND", 0);
        RECOMMEND = rVListDataSourceType;
        RVListDataSourceType rVListDataSourceType2 = new RVListDataSourceType("SEARCH_WORD", 1);
        SEARCH_WORD = rVListDataSourceType2;
        RVListDataSourceType rVListDataSourceType3 = new RVListDataSourceType("AUTHOR", 2);
        AUTHOR = rVListDataSourceType3;
        RVListDataSourceType[] rVListDataSourceTypeArr = {rVListDataSourceType, rVListDataSourceType2, rVListDataSourceType3};
        $VALUES = rVListDataSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rVListDataSourceTypeArr);
    }

    public static RVListDataSourceType valueOf(String str) {
        return (RVListDataSourceType) Enum.valueOf(RVListDataSourceType.class, str);
    }

    public RVListDataSourceType(String str, int i) {
    }
}
