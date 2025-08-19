package com.bytedance.android.shopping.abscontainer.arch.core.starter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class QueryMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QueryMethod[] $VALUES;
    public static final QueryMethod GET;
    public static final QueryMethod POST;

    public static EnumEntries<QueryMethod> getEntries() {
        return $ENTRIES;
    }

    public static QueryMethod[] values() {
        return (QueryMethod[]) $VALUES.clone();
    }

    static {
        QueryMethod queryMethod = new QueryMethod("POST", 0);
        POST = queryMethod;
        QueryMethod queryMethod2 = new QueryMethod("GET", 1);
        GET = queryMethod2;
        QueryMethod[] queryMethodArr = {queryMethod, queryMethod2};
        $VALUES = queryMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(queryMethodArr);
    }

    public static QueryMethod valueOf(String str) {
        return (QueryMethod) Enum.valueOf(QueryMethod.class, str);
    }

    public QueryMethod(String str, int i) {
    }
}
