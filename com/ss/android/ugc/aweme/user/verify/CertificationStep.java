package com.ss.android.ugc.aweme.user.verify;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CertificationStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CertificationStep[] $VALUES;
    public static final CertificationStep REVIEWING;
    public static final CertificationStep UNREVIEWED;
    public final int Type;

    public static EnumEntries<CertificationStep> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.Type;
    }

    public static CertificationStep[] values() {
        return (CertificationStep[]) $VALUES.clone();
    }

    static {
        CertificationStep certificationStep = new CertificationStep("REVIEWING", 0, 4);
        REVIEWING = certificationStep;
        CertificationStep certificationStep2 = new CertificationStep("UNREVIEWED", 1, -1);
        UNREVIEWED = certificationStep2;
        CertificationStep[] certificationStepArr = {certificationStep, certificationStep2};
        $VALUES = certificationStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(certificationStepArr);
    }

    public static CertificationStep valueOf(String str) {
        return (CertificationStep) Enum.valueOf(CertificationStep.class, str);
    }

    public CertificationStep(String str, int i, int i2) {
        this.Type = i2;
    }
}
