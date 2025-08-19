package com.ss.android.ugc.aweme.album.importpipeline.processors;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class BarrierType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BarrierType[] $VALUES;
    public static final BarrierType DEFAULT;
    public static final BarrierType RECOMMEND_FRAME;

    public static EnumEntries<BarrierType> getEntries() {
        return $ENTRIES;
    }

    public static BarrierType[] values() {
        return (BarrierType[]) $VALUES.clone();
    }

    static {
        BarrierType barrierType = new BarrierType("DEFAULT", 0);
        DEFAULT = barrierType;
        BarrierType barrierType2 = new BarrierType("RECOMMEND_FRAME", 1);
        RECOMMEND_FRAME = barrierType2;
        BarrierType[] barrierTypeArr = {barrierType, barrierType2};
        $VALUES = barrierTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(barrierTypeArr);
    }

    public static BarrierType valueOf(String str) {
        return (BarrierType) Enum.valueOf(BarrierType.class, str);
    }

    public BarrierType(String str, int i) {
    }
}
