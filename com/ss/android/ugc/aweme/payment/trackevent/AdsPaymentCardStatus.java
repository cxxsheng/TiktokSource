package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AdsPaymentCardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdsPaymentCardStatus[] $VALUES;
    public static final AdsPaymentCardStatus CLOSE;
    public static final AdsPaymentCardStatus HIDE;
    public static final AdsPaymentCardStatus SHOW;

    public static EnumEntries<AdsPaymentCardStatus> getEntries() {
        return $ENTRIES;
    }

    public static AdsPaymentCardStatus[] values() {
        return (AdsPaymentCardStatus[]) $VALUES.clone();
    }

    static {
        AdsPaymentCardStatus adsPaymentCardStatus = new AdsPaymentCardStatus("SHOW", 0);
        SHOW = adsPaymentCardStatus;
        AdsPaymentCardStatus adsPaymentCardStatus2 = new AdsPaymentCardStatus("HIDE", 1);
        HIDE = adsPaymentCardStatus2;
        AdsPaymentCardStatus adsPaymentCardStatus3 = new AdsPaymentCardStatus("CLOSE", 2);
        CLOSE = adsPaymentCardStatus3;
        AdsPaymentCardStatus[] adsPaymentCardStatusArr = {adsPaymentCardStatus, adsPaymentCardStatus2, adsPaymentCardStatus3};
        $VALUES = adsPaymentCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adsPaymentCardStatusArr);
    }

    public static AdsPaymentCardStatus valueOf(String str) {
        return (AdsPaymentCardStatus) Enum.valueOf(AdsPaymentCardStatus.class, str);
    }

    public AdsPaymentCardStatus(String str, int i) {
    }
}
