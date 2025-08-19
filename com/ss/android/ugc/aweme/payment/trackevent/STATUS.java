package com.ss.android.ugc.aweme.payment.trackevent;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class STATUS {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ STATUS[] $VALUES;
    public static final STATUS DEFAULT;
    public static final STATUS ON_TRIAL;
    public static final STATUS TRAIL_END;
    public final String value;

    public static EnumEntries<STATUS> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static STATUS[] values() {
        return (STATUS[]) $VALUES.clone();
    }

    static {
        STATUS status = new STATUS("DEFAULT", 0, "default");
        DEFAULT = status;
        STATUS status2 = new STATUS("ON_TRIAL", 1, "on_trial");
        ON_TRIAL = status2;
        STATUS status3 = new STATUS("TRAIL_END", 2, "trial_end");
        TRAIL_END = status3;
        STATUS[] statusArr = {status, status2, status3};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static STATUS valueOf(String str) {
        return (STATUS) Enum.valueOf(STATUS.class, str);
    }

    public STATUS(String str, int i, String str2) {
        this.value = str2;
    }
}
