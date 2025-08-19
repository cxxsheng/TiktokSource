package com.ss.android.ugc.aweme.im.b2c.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HighMerchantStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HighMerchantStatus[] $VALUES;
    public static final HighMerchantStatus GracePeriod;
    public static final HighMerchantStatus MetStandard;
    public static final HighMerchantStatus NotAdv;
    public static final HighMerchantStatus NotMet;
    public static final HighMerchantStatus NotReachedThreshold;
    public final int type;

    public static EnumEntries<HighMerchantStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static HighMerchantStatus[] values() {
        return (HighMerchantStatus[]) $VALUES.clone();
    }

    static {
        HighMerchantStatus highMerchantStatus = new HighMerchantStatus("NotAdv", 0, 0);
        NotAdv = highMerchantStatus;
        HighMerchantStatus highMerchantStatus2 = new HighMerchantStatus("NotReachedThreshold", 1, 1);
        NotReachedThreshold = highMerchantStatus2;
        HighMerchantStatus highMerchantStatus3 = new HighMerchantStatus("NotMet", 2, 2);
        NotMet = highMerchantStatus3;
        HighMerchantStatus highMerchantStatus4 = new HighMerchantStatus("GracePeriod", 3, 3);
        GracePeriod = highMerchantStatus4;
        HighMerchantStatus highMerchantStatus5 = new HighMerchantStatus("MetStandard", 4, 4);
        MetStandard = highMerchantStatus5;
        HighMerchantStatus[] highMerchantStatusArr = {highMerchantStatus, highMerchantStatus2, highMerchantStatus3, highMerchantStatus4, highMerchantStatus5};
        $VALUES = highMerchantStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(highMerchantStatusArr);
    }

    public static HighMerchantStatus valueOf(String str) {
        return (HighMerchantStatus) Enum.valueOf(HighMerchantStatus.class, str);
    }

    public HighMerchantStatus(String str, int i, int i2) {
        this.type = i2;
    }
}
