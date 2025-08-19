package com.ss.android.ugc.aweme.discover.tabguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class IndicatorSetColorFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IndicatorSetColorFrom[] $VALUES;
    public static final IndicatorSetColorFrom AMBIENT;
    public static final IndicatorSetColorFrom IMAGE_GUIDE;

    public static EnumEntries<IndicatorSetColorFrom> getEntries() {
        return $ENTRIES;
    }

    public static IndicatorSetColorFrom[] values() {
        return (IndicatorSetColorFrom[]) $VALUES.clone();
    }

    static {
        IndicatorSetColorFrom indicatorSetColorFrom = new IndicatorSetColorFrom("AMBIENT", 0);
        AMBIENT = indicatorSetColorFrom;
        IndicatorSetColorFrom indicatorSetColorFrom2 = new IndicatorSetColorFrom("IMAGE_GUIDE", 1);
        IMAGE_GUIDE = indicatorSetColorFrom2;
        IndicatorSetColorFrom[] indicatorSetColorFromArr = {indicatorSetColorFrom, indicatorSetColorFrom2};
        $VALUES = indicatorSetColorFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(indicatorSetColorFromArr);
    }

    public static IndicatorSetColorFrom valueOf(String str) {
        return (IndicatorSetColorFrom) Enum.valueOf(IndicatorSetColorFrom.class, str);
    }

    public IndicatorSetColorFrom(String str, int i) {
    }
}
