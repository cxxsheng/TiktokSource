package com.ss.android.ugc.aweme.shortvideo.infini.draft;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class DraftRestorerFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftRestorerFrom[] $VALUES;
    public static final DraftRestorerFrom LAUNCH_FROM_DRAFT;
    public static final DraftRestorerFrom SAVE_LOCAL_FROM_DRAFT;

    public static EnumEntries<DraftRestorerFrom> getEntries() {
        return $ENTRIES;
    }

    public static DraftRestorerFrom[] values() {
        return (DraftRestorerFrom[]) $VALUES.clone();
    }

    static {
        DraftRestorerFrom draftRestorerFrom = new DraftRestorerFrom("LAUNCH_FROM_DRAFT", 0);
        LAUNCH_FROM_DRAFT = draftRestorerFrom;
        DraftRestorerFrom draftRestorerFrom2 = new DraftRestorerFrom("SAVE_LOCAL_FROM_DRAFT", 1);
        SAVE_LOCAL_FROM_DRAFT = draftRestorerFrom2;
        DraftRestorerFrom[] draftRestorerFromArr = {draftRestorerFrom, draftRestorerFrom2};
        $VALUES = draftRestorerFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftRestorerFromArr);
    }

    public static DraftRestorerFrom valueOf(String str) {
        return (DraftRestorerFrom) Enum.valueOf(DraftRestorerFrom.class, str);
    }

    public DraftRestorerFrom(String str, int i) {
    }
}
