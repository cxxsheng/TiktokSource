package com.ss.android.ugc.aweme.account.business.login.loginpriority;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DowngradeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DowngradeType[] $VALUES;
    public static final DowngradeType FAIL_DOWNGRADE;
    public static final DowngradeType MANUAL_DOWNGRADE;
    public static final DowngradeType SHOW_DOWNGRADE;
    public static final DowngradeType UNKNOWN;
    public final int value;

    public static EnumEntries<DowngradeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DowngradeType[] values() {
        return (DowngradeType[]) $VALUES.clone();
    }

    static {
        DowngradeType downgradeType = new DowngradeType("UNKNOWN", 0, -1);
        UNKNOWN = downgradeType;
        DowngradeType downgradeType2 = new DowngradeType("SHOW_DOWNGRADE", 1, 1);
        SHOW_DOWNGRADE = downgradeType2;
        DowngradeType downgradeType3 = new DowngradeType("FAIL_DOWNGRADE", 2, 2);
        FAIL_DOWNGRADE = downgradeType3;
        DowngradeType downgradeType4 = new DowngradeType("MANUAL_DOWNGRADE", 3, 3);
        MANUAL_DOWNGRADE = downgradeType4;
        DowngradeType[] downgradeTypeArr = {downgradeType, downgradeType2, downgradeType3, downgradeType4};
        $VALUES = downgradeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downgradeTypeArr);
    }

    public static DowngradeType valueOf(String str) {
        return (DowngradeType) Enum.valueOf(DowngradeType.class, str);
    }

    public DowngradeType(String str, int i, int i2) {
        this.value = i2;
    }
}
