package com.ss.android.ugc.aweme.homepage.edit.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PinTopParamsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PinTopParamsType[] $VALUES;
    public static final PinTopParamsType COMMON;
    public static final PinTopParamsType CUSTOM;

    public static EnumEntries<PinTopParamsType> getEntries() {
        return $ENTRIES;
    }

    public static PinTopParamsType[] values() {
        return (PinTopParamsType[]) $VALUES.clone();
    }

    static {
        PinTopParamsType pinTopParamsType = new PinTopParamsType("CUSTOM", 0);
        CUSTOM = pinTopParamsType;
        PinTopParamsType pinTopParamsType2 = new PinTopParamsType("COMMON", 1);
        COMMON = pinTopParamsType2;
        PinTopParamsType[] pinTopParamsTypeArr = {pinTopParamsType, pinTopParamsType2};
        $VALUES = pinTopParamsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pinTopParamsTypeArr);
    }

    public static PinTopParamsType valueOf(String str) {
        return (PinTopParamsType) Enum.valueOf(PinTopParamsType.class, str);
    }

    public PinTopParamsType(String str, int i) {
    }
}
