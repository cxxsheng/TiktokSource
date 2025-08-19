package com.bytedance.im.core.customer_box.notify.handler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class ResultCase {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResultCase[] $VALUES;
    public static final ResultCase DELETE;
    public static final ResultCase DISCARD;
    public static final ResultCase MISS;
    public static final ResultCase UPDATE;

    public static EnumEntries<ResultCase> getEntries() {
        return $ENTRIES;
    }

    public static ResultCase[] values() {
        return (ResultCase[]) $VALUES.clone();
    }

    static {
        ResultCase resultCase = new ResultCase("DISCARD", 0);
        DISCARD = resultCase;
        ResultCase resultCase2 = new ResultCase("UPDATE", 1);
        UPDATE = resultCase2;
        ResultCase resultCase3 = new ResultCase("DELETE", 2);
        DELETE = resultCase3;
        ResultCase resultCase4 = new ResultCase("MISS", 3);
        MISS = resultCase4;
        ResultCase[] resultCaseArr = {resultCase, resultCase2, resultCase3, resultCase4};
        $VALUES = resultCaseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resultCaseArr);
    }

    public static ResultCase valueOf(String str) {
        return (ResultCase) Enum.valueOf(ResultCase.class, str);
    }

    public ResultCase(String str, int i) {
    }
}
