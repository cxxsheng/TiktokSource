package com.ss.android.ugc.aweme.poi.model.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RateTagClickEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RateTagClickEventType[] $VALUES;
    public static final RateTagClickEventType ROUTER;
    public static final RateTagClickEventType TOAST;
    public final int value;

    public static EnumEntries<RateTagClickEventType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RateTagClickEventType[] values() {
        return (RateTagClickEventType[]) $VALUES.clone();
    }

    static {
        RateTagClickEventType rateTagClickEventType = new RateTagClickEventType("TOAST", 0, 1);
        TOAST = rateTagClickEventType;
        RateTagClickEventType rateTagClickEventType2 = new RateTagClickEventType("ROUTER", 1, 2);
        ROUTER = rateTagClickEventType2;
        RateTagClickEventType[] rateTagClickEventTypeArr = {rateTagClickEventType, rateTagClickEventType2};
        $VALUES = rateTagClickEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rateTagClickEventTypeArr);
    }

    public static RateTagClickEventType valueOf(String str) {
        return (RateTagClickEventType) Enum.valueOf(RateTagClickEventType.class, str);
    }

    public RateTagClickEventType(String str, int i, int i2) {
        this.value = i2;
    }
}
