package com.ss.android.ugc.aweme.poi.model.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PoiDetailPageFeedsUIType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiDetailPageFeedsUIType[] $VALUES;
    public static final PoiDetailPageFeedsUIType AWEMES_ONLY;
    public static final PoiDetailPageFeedsUIType AWEME_TAG_RATE_MIXED;
    public final int value;

    public static EnumEntries<PoiDetailPageFeedsUIType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PoiDetailPageFeedsUIType[] values() {
        return (PoiDetailPageFeedsUIType[]) $VALUES.clone();
    }

    static {
        PoiDetailPageFeedsUIType poiDetailPageFeedsUIType = new PoiDetailPageFeedsUIType("AWEMES_ONLY", 0, 0);
        AWEMES_ONLY = poiDetailPageFeedsUIType;
        PoiDetailPageFeedsUIType poiDetailPageFeedsUIType2 = new PoiDetailPageFeedsUIType("AWEME_TAG_RATE_MIXED", 1, 1);
        AWEME_TAG_RATE_MIXED = poiDetailPageFeedsUIType2;
        PoiDetailPageFeedsUIType[] poiDetailPageFeedsUITypeArr = {poiDetailPageFeedsUIType, poiDetailPageFeedsUIType2};
        $VALUES = poiDetailPageFeedsUITypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiDetailPageFeedsUITypeArr);
    }

    public static PoiDetailPageFeedsUIType valueOf(String str) {
        return (PoiDetailPageFeedsUIType) Enum.valueOf(PoiDetailPageFeedsUIType.class, str);
    }

    public PoiDetailPageFeedsUIType(String str, int i, int i2) {
        this.value = i2;
    }
}
