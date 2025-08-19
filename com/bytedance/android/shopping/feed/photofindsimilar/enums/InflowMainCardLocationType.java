package com.bytedance.android.shopping.feed.photofindsimilar.enums;

import X.C339430DCg;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class InflowMainCardLocationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InflowMainCardLocationType[] $VALUES;
    public static final InflowMainCardLocationType BOTTOM_MAIN_CARD;
    public static final C339430DCg Companion;
    public static final InflowMainCardLocationType FULL_TOP_BAR;
    public static final InflowMainCardLocationType FULL_TOP_BIG;
    public static final InflowMainCardLocationType FULL_TOP_SMALL;
    public static final InflowMainCardLocationType HALF;
    public static final InflowMainCardLocationType TOP_MAIN_CARD;
    public final String type;

    public static EnumEntries<InflowMainCardLocationType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static InflowMainCardLocationType[] values() {
        return (InflowMainCardLocationType[]) $VALUES.clone();
    }

    static {
        InflowMainCardLocationType inflowMainCardLocationType = new InflowMainCardLocationType("HALF", 0, "");
        HALF = inflowMainCardLocationType;
        InflowMainCardLocationType inflowMainCardLocationType2 = new InflowMainCardLocationType("FULL_TOP_SMALL", 1, "full_top_small");
        FULL_TOP_SMALL = inflowMainCardLocationType2;
        InflowMainCardLocationType inflowMainCardLocationType3 = new InflowMainCardLocationType("FULL_TOP_BIG", 2, "full_top_big");
        FULL_TOP_BIG = inflowMainCardLocationType3;
        InflowMainCardLocationType inflowMainCardLocationType4 = new InflowMainCardLocationType("FULL_TOP_BAR", 3, "full_top_bar");
        FULL_TOP_BAR = inflowMainCardLocationType4;
        InflowMainCardLocationType inflowMainCardLocationType5 = new InflowMainCardLocationType("TOP_MAIN_CARD", 4, "top_main_card");
        TOP_MAIN_CARD = inflowMainCardLocationType5;
        InflowMainCardLocationType inflowMainCardLocationType6 = new InflowMainCardLocationType("BOTTOM_MAIN_CARD", 5, "bottom_main_card");
        BOTTOM_MAIN_CARD = inflowMainCardLocationType6;
        InflowMainCardLocationType[] inflowMainCardLocationTypeArr = {inflowMainCardLocationType, inflowMainCardLocationType2, inflowMainCardLocationType3, inflowMainCardLocationType4, inflowMainCardLocationType5, inflowMainCardLocationType6};
        $VALUES = inflowMainCardLocationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inflowMainCardLocationTypeArr);
        Companion = new C339430DCg();
    }

    public static InflowMainCardLocationType valueOf(String str) {
        return (InflowMainCardLocationType) Enum.valueOf(InflowMainCardLocationType.class, str);
    }

    public InflowMainCardLocationType(String str, int i, String str2) {
        this.type = str2;
    }
}
