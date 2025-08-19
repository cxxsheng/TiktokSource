package com.ss.android.ugc.luckybird.pendant.core.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PendantStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendantStatus[] $VALUES;
    public static final PendantStatus EDGE;
    public static final PendantStatus HIDE;
    public static final PendantStatus NORMAL;

    public static EnumEntries<PendantStatus> getEntries() {
        return $ENTRIES;
    }

    public static PendantStatus[] values() {
        return (PendantStatus[]) $VALUES.clone();
    }

    static {
        PendantStatus pendantStatus = new PendantStatus("NORMAL", 0);
        NORMAL = pendantStatus;
        PendantStatus pendantStatus2 = new PendantStatus("EDGE", 1);
        EDGE = pendantStatus2;
        PendantStatus pendantStatus3 = new PendantStatus("HIDE", 2);
        HIDE = pendantStatus3;
        PendantStatus[] pendantStatusArr = {pendantStatus, pendantStatus2, pendantStatus3};
        $VALUES = pendantStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendantStatusArr);
    }

    public static PendantStatus valueOf(String str) {
        return (PendantStatus) Enum.valueOf(PendantStatus.class, str);
    }

    public PendantStatus(String str, int i) {
    }
}
