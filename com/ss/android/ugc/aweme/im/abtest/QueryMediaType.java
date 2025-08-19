package com.ss.android.ugc.aweme.im.abtest;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class QueryMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueryMediaType[] $VALUES;
    public static final QueryMediaType All;
    public static final QueryMediaType OnlyPhotos;
    public static final QueryMediaType OnlyVideos;

    public static EnumEntries<QueryMediaType> getEntries() {
        return $ENTRIES;
    }

    public static QueryMediaType[] values() {
        return (QueryMediaType[]) $VALUES.clone();
    }

    static {
        QueryMediaType queryMediaType = new QueryMediaType("OnlyPhotos", 0);
        OnlyPhotos = queryMediaType;
        QueryMediaType queryMediaType2 = new QueryMediaType("OnlyVideos", 1);
        OnlyVideos = queryMediaType2;
        QueryMediaType queryMediaType3 = new QueryMediaType("All", 2);
        All = queryMediaType3;
        QueryMediaType[] queryMediaTypeArr = {queryMediaType, queryMediaType2, queryMediaType3};
        $VALUES = queryMediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queryMediaTypeArr);
    }

    public static QueryMediaType valueOf(String str) {
        return (QueryMediaType) Enum.valueOf(QueryMediaType.class, str);
    }

    public QueryMediaType(String str, int i) {
    }
}
