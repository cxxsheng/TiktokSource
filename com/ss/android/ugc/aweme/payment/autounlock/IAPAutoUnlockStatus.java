package com.ss.android.ugc.aweme.payment.autounlock;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IAPAutoUnlockStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IAPAutoUnlockStatus[] $VALUES;
    public static final IAPAutoUnlockStatus CLOSE;
    public static final IAPAutoUnlockStatus OPEN;

    public static EnumEntries<IAPAutoUnlockStatus> getEntries() {
        return $ENTRIES;
    }

    public static IAPAutoUnlockStatus[] values() {
        return (IAPAutoUnlockStatus[]) $VALUES.clone();
    }

    static {
        IAPAutoUnlockStatus iAPAutoUnlockStatus = new IAPAutoUnlockStatus("OPEN", 0);
        OPEN = iAPAutoUnlockStatus;
        IAPAutoUnlockStatus iAPAutoUnlockStatus2 = new IAPAutoUnlockStatus("CLOSE", 1);
        CLOSE = iAPAutoUnlockStatus2;
        IAPAutoUnlockStatus[] iAPAutoUnlockStatusArr = {iAPAutoUnlockStatus, iAPAutoUnlockStatus2};
        $VALUES = iAPAutoUnlockStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iAPAutoUnlockStatusArr);
    }

    public static IAPAutoUnlockStatus valueOf(String str) {
        return (IAPAutoUnlockStatus) Enum.valueOf(IAPAutoUnlockStatus.class, str);
    }

    public IAPAutoUnlockStatus(String str, int i) {
    }
}
