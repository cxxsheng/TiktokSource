package com.bytedance.android.livesdkapi.depend.model.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class AcquaintanceStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AcquaintanceStatus[] $VALUES;
    public static final AcquaintanceStatus Bosom;
    public static final AcquaintanceStatus Couples;
    public static final AcquaintanceStatus Friends;
    public static final AcquaintanceStatus Private;
    public final long value;

    public static EnumEntries<AcquaintanceStatus> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static AcquaintanceStatus[] values() {
        return (AcquaintanceStatus[]) $VALUES.clone();
    }

    static {
        AcquaintanceStatus acquaintanceStatus = new AcquaintanceStatus("Friends", 0, 1L);
        Friends = acquaintanceStatus;
        AcquaintanceStatus acquaintanceStatus2 = new AcquaintanceStatus("Private", 1, 2L);
        Private = acquaintanceStatus2;
        AcquaintanceStatus acquaintanceStatus3 = new AcquaintanceStatus("Couples", 2, 3L);
        Couples = acquaintanceStatus3;
        AcquaintanceStatus acquaintanceStatus4 = new AcquaintanceStatus("Bosom", 3, 4L);
        Bosom = acquaintanceStatus4;
        AcquaintanceStatus[] acquaintanceStatusArr = {acquaintanceStatus, acquaintanceStatus2, acquaintanceStatus3, acquaintanceStatus4};
        $VALUES = acquaintanceStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(acquaintanceStatusArr);
    }

    public static AcquaintanceStatus valueOf(String str) {
        return (AcquaintanceStatus) Enum.valueOf(AcquaintanceStatus.class, str);
    }

    public AcquaintanceStatus(String str, int i, long j) {
        this.value = j;
    }
}
