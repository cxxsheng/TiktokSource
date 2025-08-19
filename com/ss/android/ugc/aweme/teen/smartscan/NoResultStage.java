package com.ss.android.ugc.aweme.teen.smartscan;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class NoResultStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoResultStage[] $VALUES;
    public static final NoResultStage BEFORE_LAST_TIME;
    public static final NoResultStage LAST_TIME;

    public static EnumEntries<NoResultStage> getEntries() {
        return $ENTRIES;
    }

    public static NoResultStage[] values() {
        return (NoResultStage[]) $VALUES.clone();
    }

    static {
        NoResultStage noResultStage = new NoResultStage("BEFORE_LAST_TIME", 0);
        BEFORE_LAST_TIME = noResultStage;
        NoResultStage noResultStage2 = new NoResultStage("LAST_TIME", 1);
        LAST_TIME = noResultStage2;
        NoResultStage[] noResultStageArr = {noResultStage, noResultStage2};
        $VALUES = noResultStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noResultStageArr);
    }

    public static NoResultStage valueOf(String str) {
        return (NoResultStage) Enum.valueOf(NoResultStage.class, str);
    }

    public NoResultStage(String str, int i) {
    }
}
