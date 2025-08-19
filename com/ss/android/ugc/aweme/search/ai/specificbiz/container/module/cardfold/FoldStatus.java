package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.cardfold;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FoldStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FoldStatus[] $VALUES;
    public static final FoldStatus FOLD;
    public static final FoldStatus UNFOLD;

    public static EnumEntries<FoldStatus> getEntries() {
        return $ENTRIES;
    }

    public static FoldStatus[] values() {
        return (FoldStatus[]) $VALUES.clone();
    }

    static {
        FoldStatus foldStatus = new FoldStatus("FOLD", 0);
        FOLD = foldStatus;
        FoldStatus foldStatus2 = new FoldStatus("UNFOLD", 1);
        UNFOLD = foldStatus2;
        FoldStatus[] foldStatusArr = {foldStatus, foldStatus2};
        $VALUES = foldStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(foldStatusArr);
    }

    public static FoldStatus valueOf(String str) {
        return (FoldStatus) Enum.valueOf(FoldStatus.class, str);
    }

    public FoldStatus(String str, int i) {
    }
}
