package com.ss.android.ugc.aweme.search.relatedword;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RecomWordFetchStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecomWordFetchStage[] $VALUES;
    public static final RecomWordFetchStage DATA_FETCHING;
    public static final RecomWordFetchStage ENTER_DETAIL;
    public static final RecomWordFetchStage FINISHED;

    public static EnumEntries<RecomWordFetchStage> getEntries() {
        return $ENTRIES;
    }

    public static RecomWordFetchStage[] values() {
        return (RecomWordFetchStage[]) $VALUES.clone();
    }

    static {
        RecomWordFetchStage recomWordFetchStage = new RecomWordFetchStage("ENTER_DETAIL", 0);
        ENTER_DETAIL = recomWordFetchStage;
        RecomWordFetchStage recomWordFetchStage2 = new RecomWordFetchStage("DATA_FETCHING", 1);
        DATA_FETCHING = recomWordFetchStage2;
        RecomWordFetchStage recomWordFetchStage3 = new RecomWordFetchStage("FINISHED", 2);
        FINISHED = recomWordFetchStage3;
        RecomWordFetchStage[] recomWordFetchStageArr = {recomWordFetchStage, recomWordFetchStage2, recomWordFetchStage3};
        $VALUES = recomWordFetchStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recomWordFetchStageArr);
    }

    public static RecomWordFetchStage valueOf(String str) {
        return (RecomWordFetchStage) Enum.valueOf(RecomWordFetchStage.class, str);
    }

    public RecomWordFetchStage(String str, int i) {
    }
}
