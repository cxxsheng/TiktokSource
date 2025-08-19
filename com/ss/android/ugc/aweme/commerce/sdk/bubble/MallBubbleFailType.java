package com.ss.android.ugc.aweme.commerce.sdk.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes47.dex */
public final class MallBubbleFailType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallBubbleFailType[] $VALUES;
    public static final MallBubbleFailType FAMILIAR_MOVE_GUIDE_BUBBLE_SHOWED;
    public static final MallBubbleFailType LOWER_PRIORITY;
    public static final MallBubbleFailType MALL_VISIBLE;
    public static final MallBubbleFailType NOT_LOGIN;
    public static final MallBubbleFailType OUT_OF_TIME;
    public static final MallBubbleFailType SAME_UNIQUE_ID;
    public static final MallBubbleFailType TODAY_FREQUENCY_LIMITED;
    public static final MallBubbleFailType TOTAL_FREQUENCY_LIMITED;
    public static final MallBubbleFailType UNKNOWN;
    public final String message;

    public static EnumEntries<MallBubbleFailType> getEntries() {
        return $ENTRIES;
    }

    public final String getMessage() {
        return this.message;
    }

    public static MallBubbleFailType[] values() {
        return (MallBubbleFailType[]) $VALUES.clone();
    }

    static {
        MallBubbleFailType mallBubbleFailType = new MallBubbleFailType("UNKNOWN", 0, "unknown");
        UNKNOWN = mallBubbleFailType;
        MallBubbleFailType mallBubbleFailType2 = new MallBubbleFailType("LOWER_PRIORITY", 1, "lower_priority");
        LOWER_PRIORITY = mallBubbleFailType2;
        MallBubbleFailType mallBubbleFailType3 = new MallBubbleFailType("MALL_VISIBLE", 2, "mall_visible");
        MALL_VISIBLE = mallBubbleFailType3;
        MallBubbleFailType mallBubbleFailType4 = new MallBubbleFailType("NOT_LOGIN", 3, "not_login");
        NOT_LOGIN = mallBubbleFailType4;
        MallBubbleFailType mallBubbleFailType5 = new MallBubbleFailType("OUT_OF_TIME", 4, "out_of_time");
        OUT_OF_TIME = mallBubbleFailType5;
        MallBubbleFailType mallBubbleFailType6 = new MallBubbleFailType("TODAY_FREQUENCY_LIMITED", 5, "today_frequency_limited");
        TODAY_FREQUENCY_LIMITED = mallBubbleFailType6;
        MallBubbleFailType mallBubbleFailType7 = new MallBubbleFailType("TOTAL_FREQUENCY_LIMITED", 6, "total_frequency_limited");
        TOTAL_FREQUENCY_LIMITED = mallBubbleFailType7;
        MallBubbleFailType mallBubbleFailType8 = new MallBubbleFailType("SAME_UNIQUE_ID", 7, "same_unique_id");
        SAME_UNIQUE_ID = mallBubbleFailType8;
        MallBubbleFailType mallBubbleFailType9 = new MallBubbleFailType("FAMILIAR_MOVE_GUIDE_BUBBLE_SHOWED", 8, "familiar_move_guide_bubble_showed");
        FAMILIAR_MOVE_GUIDE_BUBBLE_SHOWED = mallBubbleFailType9;
        MallBubbleFailType[] mallBubbleFailTypeArr = {mallBubbleFailType, mallBubbleFailType2, mallBubbleFailType3, mallBubbleFailType4, mallBubbleFailType5, mallBubbleFailType6, mallBubbleFailType7, mallBubbleFailType8, mallBubbleFailType9};
        $VALUES = mallBubbleFailTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallBubbleFailTypeArr);
    }

    public static MallBubbleFailType valueOf(String str) {
        return (MallBubbleFailType) Enum.valueOf(MallBubbleFailType.class, str);
    }

    public MallBubbleFailType(String str, int i, String str2) {
        this.message = str2;
    }
}
