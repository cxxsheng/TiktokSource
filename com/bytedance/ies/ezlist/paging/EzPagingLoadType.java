package com.bytedance.ies.ezlist.paging;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class EzPagingLoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EzPagingLoadType[] $VALUES;
    public static final EzPagingLoadType LOAD_LATEST;
    public static final EzPagingLoadType LOAD_MORE;
    public static final EzPagingLoadType REFRESH;

    public static EnumEntries<EzPagingLoadType> getEntries() {
        return $ENTRIES;
    }

    public static EzPagingLoadType[] values() {
        return (EzPagingLoadType[]) $VALUES.clone();
    }

    static {
        EzPagingLoadType ezPagingLoadType = new EzPagingLoadType("REFRESH", 0);
        REFRESH = ezPagingLoadType;
        EzPagingLoadType ezPagingLoadType2 = new EzPagingLoadType("LOAD_MORE", 1);
        LOAD_MORE = ezPagingLoadType2;
        EzPagingLoadType ezPagingLoadType3 = new EzPagingLoadType("LOAD_LATEST", 2);
        LOAD_LATEST = ezPagingLoadType3;
        EzPagingLoadType[] ezPagingLoadTypeArr = {ezPagingLoadType, ezPagingLoadType2, ezPagingLoadType3};
        $VALUES = ezPagingLoadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ezPagingLoadTypeArr);
    }

    public static EzPagingLoadType valueOf(String str) {
        return (EzPagingLoadType) Enum.valueOf(EzPagingLoadType.class, str);
    }

    public EzPagingLoadType(String str, int i) {
    }
}
