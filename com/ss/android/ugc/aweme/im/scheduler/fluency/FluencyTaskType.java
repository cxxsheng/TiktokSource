package com.ss.android.ugc.aweme.im.scheduler.fluency;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class FluencyTaskType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FluencyTaskType[] $VALUES;
    public static final FluencyTaskType DEFAULT;
    public static final FluencyTaskType THROTTLE;

    public static EnumEntries<FluencyTaskType> getEntries() {
        return $ENTRIES;
    }

    public static FluencyTaskType[] values() {
        return (FluencyTaskType[]) $VALUES.clone();
    }

    static {
        FluencyTaskType fluencyTaskType = new FluencyTaskType("DEFAULT", 0);
        DEFAULT = fluencyTaskType;
        FluencyTaskType fluencyTaskType2 = new FluencyTaskType("THROTTLE", 1);
        THROTTLE = fluencyTaskType2;
        FluencyTaskType[] fluencyTaskTypeArr = {fluencyTaskType, fluencyTaskType2};
        $VALUES = fluencyTaskTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fluencyTaskTypeArr);
    }

    public static FluencyTaskType valueOf(String str) {
        return (FluencyTaskType) Enum.valueOf(FluencyTaskType.class, str);
    }

    public FluencyTaskType(String str, int i) {
    }
}
