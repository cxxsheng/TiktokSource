package com.ss.android.ugc.aweme.shortvideo.performance.ipm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class PointType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PointType[] $VALUES;
    public static final PointType EARLY;
    public static final PointType LATER;
    public static final PointType NORMAL;

    public static EnumEntries<PointType> getEntries() {
        return $ENTRIES;
    }

    public static PointType[] values() {
        return (PointType[]) $VALUES.clone();
    }

    static {
        PointType pointType = new PointType("NORMAL", 0);
        NORMAL = pointType;
        PointType pointType2 = new PointType("EARLY", 1);
        EARLY = pointType2;
        PointType pointType3 = new PointType("LATER", 2);
        LATER = pointType3;
        PointType[] pointTypeArr = {pointType, pointType2, pointType3};
        $VALUES = pointTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pointTypeArr);
    }

    public static PointType valueOf(String str) {
        return (PointType) Enum.valueOf(PointType.class, str);
    }

    public PointType(String str, int i) {
    }
}
