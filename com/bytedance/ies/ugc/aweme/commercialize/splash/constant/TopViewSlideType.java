package com.bytedance.ies.ugc.aweme.commercialize.splash.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class TopViewSlideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopViewSlideType[] $VALUES;
    public static final TopViewSlideType DEFAULT;
    public static final TopViewSlideType NO_RESULT;
    public static final TopViewSlideType SLIDE;

    public static EnumEntries<TopViewSlideType> getEntries() {
        return $ENTRIES;
    }

    public static TopViewSlideType[] values() {
        return (TopViewSlideType[]) $VALUES.clone();
    }

    static {
        TopViewSlideType topViewSlideType = new TopViewSlideType("DEFAULT", 0);
        DEFAULT = topViewSlideType;
        TopViewSlideType topViewSlideType2 = new TopViewSlideType("NO_RESULT", 1);
        NO_RESULT = topViewSlideType2;
        TopViewSlideType topViewSlideType3 = new TopViewSlideType("SLIDE", 2);
        SLIDE = topViewSlideType3;
        TopViewSlideType[] topViewSlideTypeArr = {topViewSlideType, topViewSlideType2, topViewSlideType3};
        $VALUES = topViewSlideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topViewSlideTypeArr);
    }

    public static TopViewSlideType valueOf(String str) {
        return (TopViewSlideType) Enum.valueOf(TopViewSlideType.class, str);
    }

    public TopViewSlideType(String str, int i) {
    }
}
