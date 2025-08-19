package com.ss.android.ugc.aweme.lvideo.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ResultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResultType[] $VALUES;
    public static final ResultType LOAD_MORE;
    public static final ResultType REFRESH;

    public static EnumEntries<ResultType> getEntries() {
        return $ENTRIES;
    }

    public static ResultType[] values() {
        return (ResultType[]) $VALUES.clone();
    }

    static {
        ResultType resultType = new ResultType("REFRESH", 0);
        REFRESH = resultType;
        ResultType resultType2 = new ResultType("LOAD_MORE", 1);
        LOAD_MORE = resultType2;
        ResultType[] resultTypeArr = {resultType, resultType2};
        $VALUES = resultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr);
    }

    public static ResultType valueOf(String str) {
        return (ResultType) Enum.valueOf(ResultType.class, str);
    }

    public ResultType(String str, int i) {
    }
}
