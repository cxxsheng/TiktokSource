package com.ss.android.ugc.aweme.im.group.impl.business.setting.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class IndicatorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IndicatorType[] $VALUES;
    public static final IndicatorType MetricTypeVisit;
    public final int value = 1;

    public static EnumEntries<IndicatorType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static IndicatorType[] values() {
        return (IndicatorType[]) $VALUES.clone();
    }

    static {
        IndicatorType indicatorType = new IndicatorType();
        MetricTypeVisit = indicatorType;
        IndicatorType[] indicatorTypeArr = {indicatorType};
        $VALUES = indicatorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(indicatorTypeArr);
    }

    public static IndicatorType valueOf(String str) {
        return (IndicatorType) Enum.valueOf(IndicatorType.class, str);
    }
}
