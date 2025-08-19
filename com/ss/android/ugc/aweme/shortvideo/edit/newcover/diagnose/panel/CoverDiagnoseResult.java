package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CoverDiagnoseResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoverDiagnoseResult[] $VALUES;
    public static final CoverDiagnoseResult AVERAGE_QUALITY;
    public static final CoverDiagnoseResult EXCELLENT_QUALITY;
    public static final CoverDiagnoseResult FAILED;
    public static final CoverDiagnoseResult POOR_QUALITY;

    public static EnumEntries<CoverDiagnoseResult> getEntries() {
        return $ENTRIES;
    }

    public static CoverDiagnoseResult[] values() {
        return (CoverDiagnoseResult[]) $VALUES.clone();
    }

    static {
        CoverDiagnoseResult coverDiagnoseResult = new CoverDiagnoseResult("POOR_QUALITY", 0);
        POOR_QUALITY = coverDiagnoseResult;
        CoverDiagnoseResult coverDiagnoseResult2 = new CoverDiagnoseResult("AVERAGE_QUALITY", 1);
        AVERAGE_QUALITY = coverDiagnoseResult2;
        CoverDiagnoseResult coverDiagnoseResult3 = new CoverDiagnoseResult("EXCELLENT_QUALITY", 2);
        EXCELLENT_QUALITY = coverDiagnoseResult3;
        CoverDiagnoseResult coverDiagnoseResult4 = new CoverDiagnoseResult("FAILED", 3);
        FAILED = coverDiagnoseResult4;
        CoverDiagnoseResult[] coverDiagnoseResultArr = {coverDiagnoseResult, coverDiagnoseResult2, coverDiagnoseResult3, coverDiagnoseResult4};
        $VALUES = coverDiagnoseResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coverDiagnoseResultArr);
    }

    public static CoverDiagnoseResult valueOf(String str) {
        return (CoverDiagnoseResult) Enum.valueOf(CoverDiagnoseResult.class, str);
    }

    public CoverDiagnoseResult(String str, int i) {
    }
}
