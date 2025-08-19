package com.ss.android.ugc.aweme.payment.adcharge.bottomaction.newdelegate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AutoUnlockNextStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoUnlockNextStatus[] $VALUES;
    public static final AutoUnlockNextStatus AUTO_UNLOCK_NEXT;
    public static final AutoUnlockNextStatus CANCEL_AUTO_UNLOCK_NEXT;
    public static final AutoUnlockNextStatus NONE;
    public static final AutoUnlockNextStatus WAIT_FOR_NEXT_ADS;

    public static EnumEntries<AutoUnlockNextStatus> getEntries() {
        return $ENTRIES;
    }

    public static AutoUnlockNextStatus[] values() {
        return (AutoUnlockNextStatus[]) $VALUES.clone();
    }

    static {
        AutoUnlockNextStatus autoUnlockNextStatus = new AutoUnlockNextStatus("NONE", 0);
        NONE = autoUnlockNextStatus;
        AutoUnlockNextStatus autoUnlockNextStatus2 = new AutoUnlockNextStatus("AUTO_UNLOCK_NEXT", 1);
        AUTO_UNLOCK_NEXT = autoUnlockNextStatus2;
        AutoUnlockNextStatus autoUnlockNextStatus3 = new AutoUnlockNextStatus("WAIT_FOR_NEXT_ADS", 2);
        WAIT_FOR_NEXT_ADS = autoUnlockNextStatus3;
        AutoUnlockNextStatus autoUnlockNextStatus4 = new AutoUnlockNextStatus("CANCEL_AUTO_UNLOCK_NEXT", 3);
        CANCEL_AUTO_UNLOCK_NEXT = autoUnlockNextStatus4;
        AutoUnlockNextStatus[] autoUnlockNextStatusArr = {autoUnlockNextStatus, autoUnlockNextStatus2, autoUnlockNextStatus3, autoUnlockNextStatus4};
        $VALUES = autoUnlockNextStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoUnlockNextStatusArr);
    }

    public static AutoUnlockNextStatus valueOf(String str) {
        return (AutoUnlockNextStatus) Enum.valueOf(AutoUnlockNextStatus.class, str);
    }

    public AutoUnlockNextStatus(String str, int i) {
    }
}
