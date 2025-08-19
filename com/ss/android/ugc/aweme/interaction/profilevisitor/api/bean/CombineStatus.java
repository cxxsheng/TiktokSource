package com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class CombineStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CombineStatus[] $VALUES;
    public static final CombineStatus VISITOR_EMPTY_RECOMMEND_EMPTY;
    public static final CombineStatus VISITOR_FAILED;
    public static final CombineStatus VISITOR_HAS_MORE_RECOMMEND_EMPTY;
    public static final CombineStatus VISITOR_HAS_MORE_RECOMMEND_HAS_MORE;
    public static final CombineStatus VISITOR_HAS_MORE_RECOMMEND_NO_MORE;
    public static final CombineStatus VISITOR_NO_MORE_RECOMMEND_EMPTY;
    public static final CombineStatus VISITOR_NO_MORE_RECOMMEND_HAS_MORE;
    public static final CombineStatus VISITOR_NO_MORE_RECOMMEND_NO_MORE;

    public static EnumEntries<CombineStatus> getEntries() {
        return $ENTRIES;
    }

    public static CombineStatus[] values() {
        return (CombineStatus[]) $VALUES.clone();
    }

    static {
        CombineStatus combineStatus = new CombineStatus("VISITOR_FAILED", 0);
        VISITOR_FAILED = combineStatus;
        CombineStatus combineStatus2 = new CombineStatus("VISITOR_EMPTY_RECOMMEND_EMPTY", 1);
        VISITOR_EMPTY_RECOMMEND_EMPTY = combineStatus2;
        CombineStatus combineStatus3 = new CombineStatus("VISITOR_NO_MORE_RECOMMEND_EMPTY", 2);
        VISITOR_NO_MORE_RECOMMEND_EMPTY = combineStatus3;
        CombineStatus combineStatus4 = new CombineStatus("VISITOR_HAS_MORE_RECOMMEND_EMPTY", 3);
        VISITOR_HAS_MORE_RECOMMEND_EMPTY = combineStatus4;
        CombineStatus combineStatus5 = new CombineStatus("VISITOR_NO_MORE_RECOMMEND_NO_MORE", 4);
        VISITOR_NO_MORE_RECOMMEND_NO_MORE = combineStatus5;
        CombineStatus combineStatus6 = new CombineStatus("VISITOR_NO_MORE_RECOMMEND_HAS_MORE", 5);
        VISITOR_NO_MORE_RECOMMEND_HAS_MORE = combineStatus6;
        CombineStatus combineStatus7 = new CombineStatus("VISITOR_HAS_MORE_RECOMMEND_NO_MORE", 6);
        VISITOR_HAS_MORE_RECOMMEND_NO_MORE = combineStatus7;
        CombineStatus combineStatus8 = new CombineStatus("VISITOR_HAS_MORE_RECOMMEND_HAS_MORE", 7);
        VISITOR_HAS_MORE_RECOMMEND_HAS_MORE = combineStatus8;
        CombineStatus[] combineStatusArr = {combineStatus, combineStatus2, combineStatus3, combineStatus4, combineStatus5, combineStatus6, combineStatus7, combineStatus8};
        $VALUES = combineStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(combineStatusArr);
    }

    public static CombineStatus valueOf(String str) {
        return (CombineStatus) Enum.valueOf(CombineStatus.class, str);
    }

    public CombineStatus(String str, int i) {
    }
}
