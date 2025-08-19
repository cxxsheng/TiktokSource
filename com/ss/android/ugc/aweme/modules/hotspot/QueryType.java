package com.ss.android.ugc.aweme.modules.hotspot;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class QueryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueryType[] $VALUES;
    public static final QueryType LOAD_MORE;
    public static final QueryType REFRESH;

    public static EnumEntries<QueryType> getEntries() {
        return $ENTRIES;
    }

    public static QueryType[] values() {
        return (QueryType[]) $VALUES.clone();
    }

    static {
        QueryType queryType = new QueryType("REFRESH", 0);
        REFRESH = queryType;
        QueryType queryType2 = new QueryType("LOAD_MORE", 1);
        LOAD_MORE = queryType2;
        QueryType[] queryTypeArr = {queryType, queryType2};
        $VALUES = queryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queryTypeArr);
    }

    public static QueryType valueOf(String str) {
        return (QueryType) Enum.valueOf(QueryType.class, str);
    }

    public QueryType(String str, int i) {
    }
}
