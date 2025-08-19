package com.ss.android.ugc.aweme.payment.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GuideWatchAllTimeCountType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideWatchAllTimeCountType[] $VALUES;
    public static final GuideWatchAllTimeCountType BACKWARDS;
    public static final GuideWatchAllTimeCountType FORWARDS;
    public static final GuideWatchAllTimeCountType UNKNOWN;
    public final int value;

    public static EnumEntries<GuideWatchAllTimeCountType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GuideWatchAllTimeCountType[] values() {
        return (GuideWatchAllTimeCountType[]) $VALUES.clone();
    }

    static {
        GuideWatchAllTimeCountType guideWatchAllTimeCountType = new GuideWatchAllTimeCountType("UNKNOWN", 0, 0);
        UNKNOWN = guideWatchAllTimeCountType;
        GuideWatchAllTimeCountType guideWatchAllTimeCountType2 = new GuideWatchAllTimeCountType("FORWARDS", 1, 1);
        FORWARDS = guideWatchAllTimeCountType2;
        GuideWatchAllTimeCountType guideWatchAllTimeCountType3 = new GuideWatchAllTimeCountType("BACKWARDS", 2, 2);
        BACKWARDS = guideWatchAllTimeCountType3;
        GuideWatchAllTimeCountType[] guideWatchAllTimeCountTypeArr = {guideWatchAllTimeCountType, guideWatchAllTimeCountType2, guideWatchAllTimeCountType3};
        $VALUES = guideWatchAllTimeCountTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideWatchAllTimeCountTypeArr);
    }

    public static GuideWatchAllTimeCountType valueOf(String str) {
        return (GuideWatchAllTimeCountType) Enum.valueOf(GuideWatchAllTimeCountType.class, str);
    }

    public GuideWatchAllTimeCountType(String str, int i, int i2) {
        this.value = i2;
    }
}
