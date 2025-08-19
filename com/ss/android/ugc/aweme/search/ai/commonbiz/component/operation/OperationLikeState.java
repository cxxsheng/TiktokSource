package com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OperationLikeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationLikeState[] $VALUES;
    public static final OperationLikeState DISLIKE;
    public static final OperationLikeState LIKE;
    public static final OperationLikeState NONE;

    public static EnumEntries<OperationLikeState> getEntries() {
        return $ENTRIES;
    }

    public static OperationLikeState[] values() {
        return (OperationLikeState[]) $VALUES.clone();
    }

    static {
        OperationLikeState operationLikeState = new OperationLikeState("NONE", 0);
        NONE = operationLikeState;
        OperationLikeState operationLikeState2 = new OperationLikeState("LIKE", 1);
        LIKE = operationLikeState2;
        OperationLikeState operationLikeState3 = new OperationLikeState("DISLIKE", 2);
        DISLIKE = operationLikeState3;
        OperationLikeState[] operationLikeStateArr = {operationLikeState, operationLikeState2, operationLikeState3};
        $VALUES = operationLikeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationLikeStateArr);
    }

    public static OperationLikeState valueOf(String str) {
        return (OperationLikeState) Enum.valueOf(OperationLikeState.class, str);
    }

    public OperationLikeState(String str, int i) {
    }
}
