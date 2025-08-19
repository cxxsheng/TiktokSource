package com.ss.android.ugc.aweme.draft.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DraftDeleteFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftDeleteFrom[] $VALUES;
    public static final DraftDeleteFrom AI_LOADING;
    public static final DraftDeleteFrom AI_SEARCH_FAILED;
    public static final DraftDeleteFrom BOX_USER_CLEAN_ALL;
    public static final DraftDeleteFrom BOX_USER_CLICK;
    public static final DraftDeleteFrom CLEAN_CACHE;
    public static final DraftDeleteFrom LORA_HISTORY;
    public static final DraftDeleteFrom POI;
    public static final DraftDeleteFrom POI_AUDIT;

    public static EnumEntries<DraftDeleteFrom> getEntries() {
        return $ENTRIES;
    }

    public static DraftDeleteFrom[] values() {
        return (DraftDeleteFrom[]) $VALUES.clone();
    }

    static {
        DraftDeleteFrom draftDeleteFrom = new DraftDeleteFrom("BOX_USER_CLICK", 0);
        BOX_USER_CLICK = draftDeleteFrom;
        DraftDeleteFrom draftDeleteFrom2 = new DraftDeleteFrom("BOX_USER_CLEAN_ALL", 1);
        BOX_USER_CLEAN_ALL = draftDeleteFrom2;
        DraftDeleteFrom draftDeleteFrom3 = new DraftDeleteFrom("CLEAN_CACHE", 2);
        CLEAN_CACHE = draftDeleteFrom3;
        DraftDeleteFrom draftDeleteFrom4 = new DraftDeleteFrom("POI", 3);
        POI = draftDeleteFrom4;
        DraftDeleteFrom draftDeleteFrom5 = new DraftDeleteFrom("POI_AUDIT", 4);
        POI_AUDIT = draftDeleteFrom5;
        DraftDeleteFrom draftDeleteFrom6 = new DraftDeleteFrom("LORA_HISTORY", 5);
        LORA_HISTORY = draftDeleteFrom6;
        DraftDeleteFrom draftDeleteFrom7 = new DraftDeleteFrom("AI_LOADING", 6);
        AI_LOADING = draftDeleteFrom7;
        DraftDeleteFrom draftDeleteFrom8 = new DraftDeleteFrom("AI_SEARCH_FAILED", 7);
        AI_SEARCH_FAILED = draftDeleteFrom8;
        DraftDeleteFrom[] draftDeleteFromArr = {draftDeleteFrom, draftDeleteFrom2, draftDeleteFrom3, draftDeleteFrom4, draftDeleteFrom5, draftDeleteFrom6, draftDeleteFrom7, draftDeleteFrom8};
        $VALUES = draftDeleteFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftDeleteFromArr);
    }

    public static DraftDeleteFrom valueOf(String str) {
        return (DraftDeleteFrom) Enum.valueOf(DraftDeleteFrom.class, str);
    }

    public DraftDeleteFrom(String str, int i) {
    }
}
