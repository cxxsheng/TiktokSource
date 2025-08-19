package com.ss.android.ugc.aweme.homepage.edit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FailRetryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FailRetryType[] $VALUES;
    public static final FailRetryType AFFECTED_BY_FREQUENCY_CONTROL;
    public static final FailRetryType NEED_CHANGE_ACCOUNT;
    public static final FailRetryType NEED_COLD_LAUNCH;
    public static final FailRetryType NEED_COLD_LAUNCH_OR_CHANGE_ACCOUNT;
    public static final FailRetryType OTHER;
    public static final FailRetryType TRY_AGAIN_LATER;

    public static EnumEntries<FailRetryType> getEntries() {
        return $ENTRIES;
    }

    public static FailRetryType[] values() {
        return (FailRetryType[]) $VALUES.clone();
    }

    static {
        FailRetryType failRetryType = new FailRetryType("NEED_COLD_LAUNCH_OR_CHANGE_ACCOUNT", 0);
        NEED_COLD_LAUNCH_OR_CHANGE_ACCOUNT = failRetryType;
        FailRetryType failRetryType2 = new FailRetryType("NEED_COLD_LAUNCH", 1);
        NEED_COLD_LAUNCH = failRetryType2;
        FailRetryType failRetryType3 = new FailRetryType("NEED_CHANGE_ACCOUNT", 2);
        NEED_CHANGE_ACCOUNT = failRetryType3;
        FailRetryType failRetryType4 = new FailRetryType("TRY_AGAIN_LATER", 3);
        TRY_AGAIN_LATER = failRetryType4;
        FailRetryType failRetryType5 = new FailRetryType("AFFECTED_BY_FREQUENCY_CONTROL", 4);
        AFFECTED_BY_FREQUENCY_CONTROL = failRetryType5;
        FailRetryType failRetryType6 = new FailRetryType("OTHER", 5);
        OTHER = failRetryType6;
        FailRetryType[] failRetryTypeArr = {failRetryType, failRetryType2, failRetryType3, failRetryType4, failRetryType5, failRetryType6};
        $VALUES = failRetryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(failRetryTypeArr);
    }

    public static FailRetryType valueOf(String str) {
        return (FailRetryType) Enum.valueOf(FailRetryType.class, str);
    }

    public FailRetryType(String str, int i) {
    }
}
