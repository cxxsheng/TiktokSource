package com.ss.android.ugc.aweme.services.specialplus;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlusStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlusStatus[] $VALUES;
    public static final PlusStatus NONE = new PlusStatus("NONE", 0, 0);
    public static final PlusStatus RANDOM = new PlusStatus("RANDOM", 1, 1);
    public static final PlusStatus STATIC = new PlusStatus("STATIC", 2, 2);
    public final int index;

    public static final /* synthetic */ PlusStatus[] $values() {
        return new PlusStatus[]{NONE, RANDOM, STATIC};
    }

    public static EnumEntries<PlusStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static PlusStatus[] values() {
        return (PlusStatus[]) $VALUES.clone();
    }

    static {
        PlusStatus[] plusStatusArr$values = $values();
        $VALUES = plusStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(plusStatusArr$values);
    }

    public static PlusStatus valueOf(String str) {
        return (PlusStatus) Enum.valueOf(PlusStatus.class, str);
    }

    public PlusStatus(String str, int i, int i2) {
        this.index = i2;
    }
}
