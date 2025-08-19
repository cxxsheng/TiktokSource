package com.ss.android.ugc.aweme.poi.model.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class RateCommonTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RateCommonTagType[] $VALUES;
    public static final RateCommonTagType IMAGE;
    public static final RateCommonTagType TEXT;
    public final int value;

    public static EnumEntries<RateCommonTagType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RateCommonTagType[] values() {
        return (RateCommonTagType[]) $VALUES.clone();
    }

    static {
        RateCommonTagType rateCommonTagType = new RateCommonTagType("IMAGE", 0, 1);
        IMAGE = rateCommonTagType;
        RateCommonTagType rateCommonTagType2 = new RateCommonTagType("TEXT", 1, 2);
        TEXT = rateCommonTagType2;
        RateCommonTagType[] rateCommonTagTypeArr = {rateCommonTagType, rateCommonTagType2};
        $VALUES = rateCommonTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rateCommonTagTypeArr);
    }

    public static RateCommonTagType valueOf(String str) {
        return (RateCommonTagType) Enum.valueOf(RateCommonTagType.class, str);
    }

    public RateCommonTagType(String str, int i, int i2) {
        this.value = i2;
    }
}
