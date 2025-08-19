package com.bytedance.locallife.aweme.groupon.basic.mob.mobquality.cover;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CoverType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoverType[] $VALUES;
    public static final CoverType STRONG_COVER;
    public static final CoverType WEAK_COVER;

    public static EnumEntries<CoverType> getEntries() {
        return $ENTRIES;
    }

    public static CoverType[] values() {
        return (CoverType[]) $VALUES.clone();
    }

    static {
        CoverType coverType = new CoverType("WEAK_COVER", 0);
        WEAK_COVER = coverType;
        CoverType coverType2 = new CoverType("STRONG_COVER", 1);
        STRONG_COVER = coverType2;
        CoverType[] coverTypeArr = {coverType, coverType2};
        $VALUES = coverTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coverTypeArr);
    }

    public static CoverType valueOf(String str) {
        return (CoverType) Enum.valueOf(CoverType.class, str);
    }

    public CoverType(String str, int i) {
    }
}
