package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TrafficFromSecondEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrafficFromSecondEnum[] $VALUES;
    public static final TrafficFromSecondEnum MALL_STROLL_BUTTON;
    public static final TrafficFromSecondEnum MALL_XTAB_BAR;
    public final String type;

    public static EnumEntries<TrafficFromSecondEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TrafficFromSecondEnum[] values() {
        return (TrafficFromSecondEnum[]) $VALUES.clone();
    }

    static {
        TrafficFromSecondEnum trafficFromSecondEnum = new TrafficFromSecondEnum("MALL_STROLL_BUTTON", 0, "mall_stroll_button");
        MALL_STROLL_BUTTON = trafficFromSecondEnum;
        TrafficFromSecondEnum trafficFromSecondEnum2 = new TrafficFromSecondEnum("MALL_XTAB_BAR", 1, "mall_xtab_bar");
        MALL_XTAB_BAR = trafficFromSecondEnum2;
        TrafficFromSecondEnum[] trafficFromSecondEnumArr = {trafficFromSecondEnum, trafficFromSecondEnum2};
        $VALUES = trafficFromSecondEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trafficFromSecondEnumArr);
    }

    public static TrafficFromSecondEnum valueOf(String str) {
        return (TrafficFromSecondEnum) Enum.valueOf(TrafficFromSecondEnum.class, str);
    }

    public TrafficFromSecondEnum(String str, int i, String str2) {
        this.type = str2;
    }
}
