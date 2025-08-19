package com.ss.android.ugc.aweme.poi.model.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class RateTagSplitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RateTagSplitType[] $VALUES;
    public static final RateTagSplitType TYPE_VERTICAL_LINE;
    public static final RateTagSplitType TYPE_WHITE_SPACE;
    public final int type;

    public static EnumEntries<RateTagSplitType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static RateTagSplitType[] values() {
        return (RateTagSplitType[]) $VALUES.clone();
    }

    static {
        RateTagSplitType rateTagSplitType = new RateTagSplitType("TYPE_WHITE_SPACE", 0, 0);
        TYPE_WHITE_SPACE = rateTagSplitType;
        RateTagSplitType rateTagSplitType2 = new RateTagSplitType("TYPE_VERTICAL_LINE", 1, 1);
        TYPE_VERTICAL_LINE = rateTagSplitType2;
        RateTagSplitType[] rateTagSplitTypeArr = {rateTagSplitType, rateTagSplitType2};
        $VALUES = rateTagSplitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rateTagSplitTypeArr);
    }

    public static RateTagSplitType valueOf(String str) {
        return (RateTagSplitType) Enum.valueOf(RateTagSplitType.class, str);
    }

    public RateTagSplitType(String str, int i, int i2) {
        this.type = i2;
    }
}
