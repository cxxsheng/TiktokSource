package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CeRePurChaseButtonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CeRePurChaseButtonStatus[] $VALUES;
    public static final CeRePurChaseButtonStatus CONFIRM;
    public static final CeRePurChaseButtonStatus PRICE;

    public static EnumEntries<CeRePurChaseButtonStatus> getEntries() {
        return $ENTRIES;
    }

    public static CeRePurChaseButtonStatus[] values() {
        return (CeRePurChaseButtonStatus[]) $VALUES.clone();
    }

    static {
        CeRePurChaseButtonStatus ceRePurChaseButtonStatus = new CeRePurChaseButtonStatus("PRICE", 0);
        PRICE = ceRePurChaseButtonStatus;
        CeRePurChaseButtonStatus ceRePurChaseButtonStatus2 = new CeRePurChaseButtonStatus("CONFIRM", 1);
        CONFIRM = ceRePurChaseButtonStatus2;
        CeRePurChaseButtonStatus[] ceRePurChaseButtonStatusArr = {ceRePurChaseButtonStatus, ceRePurChaseButtonStatus2};
        $VALUES = ceRePurChaseButtonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ceRePurChaseButtonStatusArr);
    }

    public static CeRePurChaseButtonStatus valueOf(String str) {
        return (CeRePurChaseButtonStatus) Enum.valueOf(CeRePurChaseButtonStatus.class, str);
    }

    public CeRePurChaseButtonStatus(String str, int i) {
    }
}
