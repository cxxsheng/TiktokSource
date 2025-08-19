package com.ss.android.ugc.aweme.album.repo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class QueryMediaTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueryMediaTypes[] $VALUES;
    public static final QueryMediaTypes All;
    public static final QueryMediaTypes OnlyPhotos;
    public static final QueryMediaTypes OnlyVideos;

    public static EnumEntries<QueryMediaTypes> getEntries() {
        return $ENTRIES;
    }

    public static QueryMediaTypes[] values() {
        return (QueryMediaTypes[]) $VALUES.clone();
    }

    static {
        QueryMediaTypes queryMediaTypes = new QueryMediaTypes("OnlyPhotos", 0);
        OnlyPhotos = queryMediaTypes;
        QueryMediaTypes queryMediaTypes2 = new QueryMediaTypes("OnlyVideos", 1);
        OnlyVideos = queryMediaTypes2;
        QueryMediaTypes queryMediaTypes3 = new QueryMediaTypes("All", 2);
        All = queryMediaTypes3;
        QueryMediaTypes[] queryMediaTypesArr = {queryMediaTypes, queryMediaTypes2, queryMediaTypes3};
        $VALUES = queryMediaTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queryMediaTypesArr);
    }

    public static QueryMediaTypes valueOf(String str) {
        return (QueryMediaTypes) Enum.valueOf(QueryMediaTypes.class, str);
    }

    public QueryMediaTypes(String str, int i) {
    }
}
