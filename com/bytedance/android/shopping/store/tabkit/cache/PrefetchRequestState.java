package com.bytedance.android.shopping.store.tabkit.cache;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PrefetchRequestState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrefetchRequestState[] $VALUES;
    public static final PrefetchRequestState MATCH_QUERY_FAILED;
    public static final PrefetchRequestState MATCH_SUCCESS_EXPIRED;
    public static final PrefetchRequestState MATCH_SUCCESS_NORMAL;
    public static final PrefetchRequestState NO_MATCH;
    public static final PrefetchRequestState NO_STORE;
    public final int value;

    public static EnumEntries<PrefetchRequestState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PrefetchRequestState[] values() {
        return (PrefetchRequestState[]) $VALUES.clone();
    }

    static {
        PrefetchRequestState prefetchRequestState = new PrefetchRequestState("NO_MATCH", 0, -1);
        NO_MATCH = prefetchRequestState;
        PrefetchRequestState prefetchRequestState2 = new PrefetchRequestState("NO_STORE", 1, 0);
        NO_STORE = prefetchRequestState2;
        PrefetchRequestState prefetchRequestState3 = new PrefetchRequestState("MATCH_SUCCESS_NORMAL", 2, 1);
        MATCH_SUCCESS_NORMAL = prefetchRequestState3;
        PrefetchRequestState prefetchRequestState4 = new PrefetchRequestState("MATCH_SUCCESS_EXPIRED", 3, 2);
        MATCH_SUCCESS_EXPIRED = prefetchRequestState4;
        PrefetchRequestState prefetchRequestState5 = new PrefetchRequestState("MATCH_QUERY_FAILED", 4, 3);
        MATCH_QUERY_FAILED = prefetchRequestState5;
        PrefetchRequestState[] prefetchRequestStateArr = {prefetchRequestState, prefetchRequestState2, prefetchRequestState3, prefetchRequestState4, prefetchRequestState5};
        $VALUES = prefetchRequestStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(prefetchRequestStateArr);
    }

    public static PrefetchRequestState valueOf(String str) {
        return (PrefetchRequestState) Enum.valueOf(PrefetchRequestState.class, str);
    }

    public PrefetchRequestState(String str, int i, int i2) {
        this.value = i2;
    }
}
