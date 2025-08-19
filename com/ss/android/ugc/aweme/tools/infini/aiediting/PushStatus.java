package com.ss.android.ugc.aweme.tools.infini.aiediting;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class PushStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PushStatus[] $VALUES;
    public static final PushStatus FAIL;
    public static final PushStatus SUCCESS;
    public static final PushStatus UPDATE;

    public static EnumEntries<PushStatus> getEntries() {
        return $ENTRIES;
    }

    public static PushStatus[] values() {
        return (PushStatus[]) $VALUES.clone();
    }

    static {
        PushStatus pushStatus = new PushStatus("SUCCESS", 0);
        SUCCESS = pushStatus;
        PushStatus pushStatus2 = new PushStatus("FAIL", 1);
        FAIL = pushStatus2;
        PushStatus pushStatus3 = new PushStatus("UPDATE", 2);
        UPDATE = pushStatus3;
        PushStatus[] pushStatusArr = {pushStatus, pushStatus2, pushStatus3};
        $VALUES = pushStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pushStatusArr);
    }

    public static PushStatus valueOf(String str) {
        return (PushStatus) Enum.valueOf(PushStatus.class, str);
    }

    public PushStatus(String str, int i) {
    }
}
