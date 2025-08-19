package com.ss.android.ugc.aweme.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class StepMobType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StepMobType[] $VALUES;
    public static final StepMobType COVER;
    public static final StepMobType DETAIL;
    public static final StepMobType FEED;

    public static EnumEntries<StepMobType> getEntries() {
        return $ENTRIES;
    }

    public static StepMobType[] values() {
        return (StepMobType[]) $VALUES.clone();
    }

    static {
        StepMobType stepMobType = new StepMobType("DETAIL", 0);
        DETAIL = stepMobType;
        StepMobType stepMobType2 = new StepMobType("FEED", 1);
        FEED = stepMobType2;
        StepMobType stepMobType3 = new StepMobType("COVER", 2);
        COVER = stepMobType3;
        StepMobType[] stepMobTypeArr = {stepMobType, stepMobType2, stepMobType3};
        $VALUES = stepMobTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stepMobTypeArr);
    }

    public static StepMobType valueOf(String str) {
        return (StepMobType) Enum.valueOf(StepMobType.class, str);
    }

    public StepMobType(String str, int i) {
    }
}
