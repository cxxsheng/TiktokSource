package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class DraftTransStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DraftTransStage[] $VALUES;
    public static final DraftTransStage END;
    public static final DraftTransStage ENSURE;
    public static final DraftTransStage IDLE;
    public static final DraftTransStage INIT;
    public static final DraftTransStage RETRY;
    public static final DraftTransStage STOP;
    public static final DraftTransStage TRANSFER;

    public static EnumEntries<DraftTransStage> getEntries() {
        return $ENTRIES;
    }

    public static DraftTransStage[] values() {
        return (DraftTransStage[]) $VALUES.clone();
    }

    static {
        DraftTransStage draftTransStage = new DraftTransStage("IDLE", 0);
        IDLE = draftTransStage;
        DraftTransStage draftTransStage2 = new DraftTransStage("INIT", 1);
        INIT = draftTransStage2;
        DraftTransStage draftTransStage3 = new DraftTransStage("ENSURE", 2);
        ENSURE = draftTransStage3;
        DraftTransStage draftTransStage4 = new DraftTransStage("TRANSFER", 3);
        TRANSFER = draftTransStage4;
        DraftTransStage draftTransStage5 = new DraftTransStage("END", 4);
        END = draftTransStage5;
        DraftTransStage draftTransStage6 = new DraftTransStage("RETRY", 5);
        RETRY = draftTransStage6;
        DraftTransStage draftTransStage7 = new DraftTransStage("STOP", 6);
        STOP = draftTransStage7;
        DraftTransStage[] draftTransStageArr = {draftTransStage, draftTransStage2, draftTransStage3, draftTransStage4, draftTransStage5, draftTransStage6, draftTransStage7};
        $VALUES = draftTransStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(draftTransStageArr);
    }

    public static DraftTransStage valueOf(String str) {
        return (DraftTransStage) Enum.valueOf(DraftTransStage.class, str);
    }

    public DraftTransStage(String str, int i) {
    }
}
