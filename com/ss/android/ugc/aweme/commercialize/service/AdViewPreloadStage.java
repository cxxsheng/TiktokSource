package com.ss.android.ugc.aweme.commercialize.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class AdViewPreloadStage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdViewPreloadStage[] $VALUES;
    public static final AdViewPreloadStage STAGE_BIND;
    public static final AdViewPreloadStage STAGE_CREATE;
    public static final AdViewPreloadStage STAGE_NONE;
    public static final AdViewPreloadStage STAGE_SELECTED;

    public static EnumEntries<AdViewPreloadStage> getEntries() {
        return $ENTRIES;
    }

    public static AdViewPreloadStage[] values() {
        return (AdViewPreloadStage[]) $VALUES.clone();
    }

    static {
        AdViewPreloadStage adViewPreloadStage = new AdViewPreloadStage("STAGE_NONE", 0);
        STAGE_NONE = adViewPreloadStage;
        AdViewPreloadStage adViewPreloadStage2 = new AdViewPreloadStage("STAGE_CREATE", 1);
        STAGE_CREATE = adViewPreloadStage2;
        AdViewPreloadStage adViewPreloadStage3 = new AdViewPreloadStage("STAGE_BIND", 2);
        STAGE_BIND = adViewPreloadStage3;
        AdViewPreloadStage adViewPreloadStage4 = new AdViewPreloadStage("STAGE_SELECTED", 3);
        STAGE_SELECTED = adViewPreloadStage4;
        AdViewPreloadStage[] adViewPreloadStageArr = {adViewPreloadStage, adViewPreloadStage2, adViewPreloadStage3, adViewPreloadStage4};
        $VALUES = adViewPreloadStageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adViewPreloadStageArr);
    }

    public static AdViewPreloadStage valueOf(String str) {
        return (AdViewPreloadStage) Enum.valueOf(AdViewPreloadStage.class, str);
    }

    public AdViewPreloadStage(String str, int i) {
    }
}
