package com.ss.android.ugc.aweme.aigc.loading;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class UnifyAIGCLoadingTopRightStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnifyAIGCLoadingTopRightStatus[] $VALUES;
    public static final UnifyAIGCLoadingTopRightStatus ALPHA;
    public static final UnifyAIGCLoadingTopRightStatus GONE;
    public static final UnifyAIGCLoadingTopRightStatus VISIBLE;

    public static EnumEntries<UnifyAIGCLoadingTopRightStatus> getEntries() {
        return $ENTRIES;
    }

    public static UnifyAIGCLoadingTopRightStatus[] values() {
        return (UnifyAIGCLoadingTopRightStatus[]) $VALUES.clone();
    }

    static {
        UnifyAIGCLoadingTopRightStatus unifyAIGCLoadingTopRightStatus = new UnifyAIGCLoadingTopRightStatus("VISIBLE", 0);
        VISIBLE = unifyAIGCLoadingTopRightStatus;
        UnifyAIGCLoadingTopRightStatus unifyAIGCLoadingTopRightStatus2 = new UnifyAIGCLoadingTopRightStatus("GONE", 1);
        GONE = unifyAIGCLoadingTopRightStatus2;
        UnifyAIGCLoadingTopRightStatus unifyAIGCLoadingTopRightStatus3 = new UnifyAIGCLoadingTopRightStatus("ALPHA", 2);
        ALPHA = unifyAIGCLoadingTopRightStatus3;
        UnifyAIGCLoadingTopRightStatus[] unifyAIGCLoadingTopRightStatusArr = {unifyAIGCLoadingTopRightStatus, unifyAIGCLoadingTopRightStatus2, unifyAIGCLoadingTopRightStatus3};
        $VALUES = unifyAIGCLoadingTopRightStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unifyAIGCLoadingTopRightStatusArr);
    }

    public static UnifyAIGCLoadingTopRightStatus valueOf(String str) {
        return (UnifyAIGCLoadingTopRightStatus) Enum.valueOf(UnifyAIGCLoadingTopRightStatus.class, str);
    }

    public UnifyAIGCLoadingTopRightStatus(String str, int i) {
    }
}
