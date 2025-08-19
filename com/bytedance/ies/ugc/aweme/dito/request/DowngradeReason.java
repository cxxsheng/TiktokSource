package com.bytedance.ies.ugc.aweme.dito.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DowngradeReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DowngradeReason[] $VALUES;
    public static final DowngradeReason DEFAULT;
    public static final DowngradeReason NOT_OPEN;
    public static final DowngradeReason RESPONSE_NOT_SUPPORT;
    public static final DowngradeReason SELF_DOWNGRADE;

    public static EnumEntries<DowngradeReason> getEntries() {
        return $ENTRIES;
    }

    public static DowngradeReason[] values() {
        return (DowngradeReason[]) $VALUES.clone();
    }

    static {
        DowngradeReason downgradeReason = new DowngradeReason("NOT_OPEN", 0);
        NOT_OPEN = downgradeReason;
        DowngradeReason downgradeReason2 = new DowngradeReason("SELF_DOWNGRADE", 1);
        SELF_DOWNGRADE = downgradeReason2;
        DowngradeReason downgradeReason3 = new DowngradeReason("RESPONSE_NOT_SUPPORT", 2);
        RESPONSE_NOT_SUPPORT = downgradeReason3;
        DowngradeReason downgradeReason4 = new DowngradeReason("DEFAULT", 3);
        DEFAULT = downgradeReason4;
        DowngradeReason[] downgradeReasonArr = {downgradeReason, downgradeReason2, downgradeReason3, downgradeReason4};
        $VALUES = downgradeReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downgradeReasonArr);
    }

    public static DowngradeReason valueOf(String str) {
        return (DowngradeReason) Enum.valueOf(DowngradeReason.class, str);
    }

    public DowngradeReason(String str, int i) {
    }
}
