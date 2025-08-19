package com.ss.android.ugc.aweme.innerpush.api.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class InnerPushDisplayQueryResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InnerPushDisplayQueryResult[] $VALUES;
    public static final InnerPushDisplayQueryResult QueryResultYes = new InnerPushDisplayQueryResult("QueryResultYes", 0);
    public static final InnerPushDisplayQueryResult QueryResultAbandon = new InnerPushDisplayQueryResult("QueryResultAbandon", 1);
    public static final InnerPushDisplayQueryResult QueryResultNext = new InnerPushDisplayQueryResult("QueryResultNext", 2);

    public static final /* synthetic */ InnerPushDisplayQueryResult[] $values() {
        return new InnerPushDisplayQueryResult[]{QueryResultYes, QueryResultAbandon, QueryResultNext};
    }

    public static EnumEntries<InnerPushDisplayQueryResult> getEntries() {
        return $ENTRIES;
    }

    public static InnerPushDisplayQueryResult[] values() {
        return (InnerPushDisplayQueryResult[]) $VALUES.clone();
    }

    static {
        InnerPushDisplayQueryResult[] innerPushDisplayQueryResultArr$values = $values();
        $VALUES = innerPushDisplayQueryResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(innerPushDisplayQueryResultArr$values);
    }

    public static InnerPushDisplayQueryResult valueOf(String str) {
        return (InnerPushDisplayQueryResult) Enum.valueOf(InnerPushDisplayQueryResult.class, str);
    }

    public InnerPushDisplayQueryResult(String str, int i) {
    }
}
