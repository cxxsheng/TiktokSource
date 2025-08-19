package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class AdsPaymentBottomButtonStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdsPaymentBottomButtonStatus[] $VALUES;
    public static final AdsPaymentBottomButtonStatus DOUBLE_EMPHASIZE;
    public static final AdsPaymentBottomButtonStatus DOUBLE_EMPHASIZE_SWEEP;
    public static final AdsPaymentBottomButtonStatus DOUBLE_NORMAL;
    public static final AdsPaymentBottomButtonStatus NONE;
    public static final AdsPaymentBottomButtonStatus SINGLE_EMPHASIZE;
    public static final AdsPaymentBottomButtonStatus SINGLE_NORMAL;
    public final boolean needSweepEmphasize;

    public static EnumEntries<AdsPaymentBottomButtonStatus> getEntries() {
        return $ENTRIES;
    }

    public final boolean getNeedSweepEmphasize() {
        return this.needSweepEmphasize;
    }

    public static AdsPaymentBottomButtonStatus[] values() {
        return (AdsPaymentBottomButtonStatus[]) $VALUES.clone();
    }

    static {
        AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus = new AdsPaymentBottomButtonStatus("NONE", 0, false);
        NONE = adsPaymentBottomButtonStatus;
        AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus2 = new AdsPaymentBottomButtonStatus("SINGLE_NORMAL", 1, false);
        SINGLE_NORMAL = adsPaymentBottomButtonStatus2;
        AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus3 = new AdsPaymentBottomButtonStatus("SINGLE_EMPHASIZE", 2, false);
        SINGLE_EMPHASIZE = adsPaymentBottomButtonStatus3;
        AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus4 = new AdsPaymentBottomButtonStatus("DOUBLE_NORMAL", 3, false);
        DOUBLE_NORMAL = adsPaymentBottomButtonStatus4;
        AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus5 = new AdsPaymentBottomButtonStatus("DOUBLE_EMPHASIZE", 4, false);
        DOUBLE_EMPHASIZE = adsPaymentBottomButtonStatus5;
        AdsPaymentBottomButtonStatus adsPaymentBottomButtonStatus6 = new AdsPaymentBottomButtonStatus("DOUBLE_EMPHASIZE_SWEEP", 5, true);
        DOUBLE_EMPHASIZE_SWEEP = adsPaymentBottomButtonStatus6;
        AdsPaymentBottomButtonStatus[] adsPaymentBottomButtonStatusArr = {adsPaymentBottomButtonStatus, adsPaymentBottomButtonStatus2, adsPaymentBottomButtonStatus3, adsPaymentBottomButtonStatus4, adsPaymentBottomButtonStatus5, adsPaymentBottomButtonStatus6};
        $VALUES = adsPaymentBottomButtonStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adsPaymentBottomButtonStatusArr);
    }

    public static AdsPaymentBottomButtonStatus valueOf(String str) {
        return (AdsPaymentBottomButtonStatus) Enum.valueOf(AdsPaymentBottomButtonStatus.class, str);
    }

    public AdsPaymentBottomButtonStatus(String str, int i, boolean z) {
        this.needSweepEmphasize = z;
    }
}
