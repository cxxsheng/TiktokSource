package com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExposedCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExposedCardType[] $VALUES;
    public static final ExposedCardType Outer;
    public static final ExposedCardType OuterAndInner;
    public final int value;

    public static EnumEntries<ExposedCardType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExposedCardType[] values() {
        return (ExposedCardType[]) $VALUES.clone();
    }

    static {
        ExposedCardType exposedCardType = new ExposedCardType("Outer", 0, 3000);
        Outer = exposedCardType;
        ExposedCardType exposedCardType2 = new ExposedCardType("OuterAndInner", 1, 3001);
        OuterAndInner = exposedCardType2;
        ExposedCardType[] exposedCardTypeArr = {exposedCardType, exposedCardType2};
        $VALUES = exposedCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exposedCardTypeArr);
    }

    public static ExposedCardType valueOf(String str) {
        return (ExposedCardType) Enum.valueOf(ExposedCardType.class, str);
    }

    public ExposedCardType(String str, int i, int i2) {
        this.value = i2;
    }
}
