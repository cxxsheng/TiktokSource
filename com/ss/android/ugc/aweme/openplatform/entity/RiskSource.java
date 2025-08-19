package com.ss.android.ugc.aweme.openplatform.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class RiskSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RiskSource[] $VALUES;
    public static final RiskSource AUTH_INFO;
    public static final RiskSource SCAN_QR_CODE;

    public static EnumEntries<RiskSource> getEntries() {
        return $ENTRIES;
    }

    public static RiskSource[] values() {
        return (RiskSource[]) $VALUES.clone();
    }

    static {
        RiskSource riskSource = new RiskSource("SCAN_QR_CODE", 0);
        SCAN_QR_CODE = riskSource;
        RiskSource riskSource2 = new RiskSource("AUTH_INFO", 1);
        AUTH_INFO = riskSource2;
        RiskSource[] riskSourceArr = {riskSource, riskSource2};
        $VALUES = riskSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(riskSourceArr);
    }

    public static RiskSource valueOf(String str) {
        return (RiskSource) Enum.valueOf(RiskSource.class, str);
    }

    public RiskSource(String str, int i) {
    }
}
