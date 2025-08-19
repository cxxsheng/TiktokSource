package com.ss.android.ugc.aweme.localize.storage.condition;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class CombinationOperator {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CombinationOperator[] $VALUES;
    public static final CombinationOperator AND;
    public static final CombinationOperator OR;

    public static EnumEntries<CombinationOperator> getEntries() {
        return $ENTRIES;
    }

    public static CombinationOperator[] values() {
        return (CombinationOperator[]) $VALUES.clone();
    }

    static {
        CombinationOperator combinationOperator = new CombinationOperator("AND", 0);
        AND = combinationOperator;
        CombinationOperator combinationOperator2 = new CombinationOperator("OR", 1);
        OR = combinationOperator2;
        CombinationOperator[] combinationOperatorArr = {combinationOperator, combinationOperator2};
        $VALUES = combinationOperatorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(combinationOperatorArr);
    }

    public static CombinationOperator valueOf(String str) {
        return (CombinationOperator) Enum.valueOf(CombinationOperator.class, str);
    }

    public CombinationOperator(String str, int i) {
    }
}
