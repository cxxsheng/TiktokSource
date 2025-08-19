package com.ss.android.ugc.aweme.homepage.edit.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PinTopTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PinTopTriggerType[] $VALUES;
    public static final PinTopTriggerType COMMON;
    public static final PinTopTriggerType CUSTOM;
    public final String strValue;

    public static EnumEntries<PinTopTriggerType> getEntries() {
        return $ENTRIES;
    }

    public final String getStrValue() {
        return this.strValue;
    }

    public static PinTopTriggerType[] values() {
        return (PinTopTriggerType[]) $VALUES.clone();
    }

    static {
        PinTopTriggerType pinTopTriggerType = new PinTopTriggerType("CUSTOM", 0, "custom");
        CUSTOM = pinTopTriggerType;
        PinTopTriggerType pinTopTriggerType2 = new PinTopTriggerType("COMMON", 1, "hp");
        COMMON = pinTopTriggerType2;
        PinTopTriggerType[] pinTopTriggerTypeArr = {pinTopTriggerType, pinTopTriggerType2};
        $VALUES = pinTopTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pinTopTriggerTypeArr);
    }

    public static PinTopTriggerType valueOf(String str) {
        return (PinTopTriggerType) Enum.valueOf(PinTopTriggerType.class, str);
    }

    public PinTopTriggerType(String str, int i, String str2) {
        this.strValue = str2;
    }
}
