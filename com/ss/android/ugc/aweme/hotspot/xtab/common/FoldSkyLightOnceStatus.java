package com.ss.android.ugc.aweme.hotspot.xtab.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FoldSkyLightOnceStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FoldSkyLightOnceStatus[] $VALUES;
    public static final FoldSkyLightOnceStatus FOLD_SKY_LIGHT;
    public static final FoldSkyLightOnceStatus NOT_FOLD_SKY_LIGHT;
    public static final FoldSkyLightOnceStatus NOT_SET;

    public static EnumEntries<FoldSkyLightOnceStatus> getEntries() {
        return $ENTRIES;
    }

    public static FoldSkyLightOnceStatus[] values() {
        return (FoldSkyLightOnceStatus[]) $VALUES.clone();
    }

    static {
        FoldSkyLightOnceStatus foldSkyLightOnceStatus = new FoldSkyLightOnceStatus("NOT_SET", 0);
        NOT_SET = foldSkyLightOnceStatus;
        FoldSkyLightOnceStatus foldSkyLightOnceStatus2 = new FoldSkyLightOnceStatus("FOLD_SKY_LIGHT", 1);
        FOLD_SKY_LIGHT = foldSkyLightOnceStatus2;
        FoldSkyLightOnceStatus foldSkyLightOnceStatus3 = new FoldSkyLightOnceStatus("NOT_FOLD_SKY_LIGHT", 2);
        NOT_FOLD_SKY_LIGHT = foldSkyLightOnceStatus3;
        FoldSkyLightOnceStatus[] foldSkyLightOnceStatusArr = {foldSkyLightOnceStatus, foldSkyLightOnceStatus2, foldSkyLightOnceStatus3};
        $VALUES = foldSkyLightOnceStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(foldSkyLightOnceStatusArr);
    }

    public static FoldSkyLightOnceStatus valueOf(String str) {
        return (FoldSkyLightOnceStatus) Enum.valueOf(FoldSkyLightOnceStatus.class, str);
    }

    public FoldSkyLightOnceStatus(String str, int i) {
    }
}
