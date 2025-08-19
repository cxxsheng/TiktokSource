package com.ss.android.ugc.aweme.poi.ugc.component.feed_photos;

import X.C192181100i;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class RateCommonTagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RateCommonTagType[] $VALUES;
    public static final RateCommonTagType AFTER_CONSUME;
    public static final RateCommonTagType AFTER_CONSUME_FOR_SUB_SCORE;
    public static final RateCommonTagType ATTITUDE;
    public static final RateCommonTagType CONSUME_AGAIN;
    public static final C192181100i Companion;
    public static final RateCommonTagType PIC_ON_SITE;
    public static final RateCommonTagType RATE_ON_SITE;
    public static final RateCommonTagType SUB_SCORE;
    public static final Integer[] order;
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

    /* JADX WARN: Type inference failed for: r0v10, types: [X.100i] */
    static {
        RateCommonTagType rateCommonTagType = new RateCommonTagType("CONSUME_AGAIN", 0, 12);
        CONSUME_AGAIN = rateCommonTagType;
        RateCommonTagType rateCommonTagType2 = new RateCommonTagType("ATTITUDE", 1, 20);
        ATTITUDE = rateCommonTagType2;
        RateCommonTagType rateCommonTagType3 = new RateCommonTagType("AFTER_CONSUME", 2, 21);
        AFTER_CONSUME = rateCommonTagType3;
        RateCommonTagType rateCommonTagType4 = new RateCommonTagType("SUB_SCORE", 3, 22);
        SUB_SCORE = rateCommonTagType4;
        RateCommonTagType rateCommonTagType5 = new RateCommonTagType("AFTER_CONSUME_FOR_SUB_SCORE", 4, 23);
        AFTER_CONSUME_FOR_SUB_SCORE = rateCommonTagType5;
        RateCommonTagType rateCommonTagType6 = new RateCommonTagType("PIC_ON_SITE", 5, 27);
        PIC_ON_SITE = rateCommonTagType6;
        RateCommonTagType rateCommonTagType7 = new RateCommonTagType("RATE_ON_SITE", 6, 28);
        RATE_ON_SITE = rateCommonTagType7;
        RateCommonTagType[] rateCommonTagTypeArr = {rateCommonTagType, rateCommonTagType2, rateCommonTagType3, rateCommonTagType4, rateCommonTagType5, rateCommonTagType6, rateCommonTagType7};
        $VALUES = rateCommonTagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rateCommonTagTypeArr);
        Companion = new Object() { // from class: X.100i
        };
        order = new Integer[]{Integer.valueOf(rateCommonTagType4.value), Integer.valueOf(rateCommonTagType3.value), Integer.valueOf(rateCommonTagType5.value), Integer.valueOf(rateCommonTagType.value), Integer.valueOf(rateCommonTagType6.value), Integer.valueOf(rateCommonTagType7.value)};
    }

    public static RateCommonTagType valueOf(String str) {
        return (RateCommonTagType) Enum.valueOf(RateCommonTagType.class, str);
    }

    public RateCommonTagType(String str, int i, int i2) {
        this.value = i2;
    }
}
