package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SEIType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SEIType[] $VALUES;
    public static final SEIType EFFECT_GAME;
    public static final SEIType FEED_SHARE;
    public final int value;

    public static EnumEntries<SEIType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SEIType[] values() {
        return (SEIType[]) $VALUES.clone();
    }

    static {
        SEIType sEIType = new SEIType("FEED_SHARE", 0, 0);
        FEED_SHARE = sEIType;
        SEIType sEIType2 = new SEIType("EFFECT_GAME", 1, 1);
        EFFECT_GAME = sEIType2;
        SEIType[] sEITypeArr = {sEIType, sEIType2};
        $VALUES = sEITypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sEITypeArr);
    }

    public static SEIType valueOf(String str) {
        return (SEIType) Enum.valueOf(SEIType.class, str);
    }

    public SEIType(String str, int i, int i2) {
        this.value = i2;
    }
}
