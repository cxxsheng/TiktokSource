package com.bytedance.ies.ugc.aweme.dito.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FmpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FmpType[] $VALUES;
    public static final FmpType Normal;
    public static final FmpType Timeout;
    public static final FmpType Touch;

    public static EnumEntries<FmpType> getEntries() {
        return $ENTRIES;
    }

    public static FmpType[] values() {
        return (FmpType[]) $VALUES.clone();
    }

    static {
        FmpType fmpType = new FmpType("Normal", 0);
        Normal = fmpType;
        FmpType fmpType2 = new FmpType("Touch", 1);
        Touch = fmpType2;
        FmpType fmpType3 = new FmpType("Timeout", 2);
        Timeout = fmpType3;
        FmpType[] fmpTypeArr = {fmpType, fmpType2, fmpType3};
        $VALUES = fmpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fmpTypeArr);
    }

    public static FmpType valueOf(String str) {
        return (FmpType) Enum.valueOf(FmpType.class, str);
    }

    public FmpType(String str, int i) {
    }
}
