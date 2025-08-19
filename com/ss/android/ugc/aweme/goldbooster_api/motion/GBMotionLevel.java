package com.ss.android.ugc.aweme.goldbooster_api.motion;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GBMotionLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GBMotionLevel[] $VALUES;
    public static final GBMotionLevel MOTION_LEVEL_HIGH;
    public static final GBMotionLevel MOTION_LEVEL_LOW;
    public static final GBMotionLevel MOTION_LEVEL_NORMAL;

    public static EnumEntries<GBMotionLevel> getEntries() {
        return $ENTRIES;
    }

    public static GBMotionLevel[] values() {
        return (GBMotionLevel[]) $VALUES.clone();
    }

    static {
        GBMotionLevel gBMotionLevel = new GBMotionLevel("MOTION_LEVEL_LOW", 0);
        MOTION_LEVEL_LOW = gBMotionLevel;
        GBMotionLevel gBMotionLevel2 = new GBMotionLevel("MOTION_LEVEL_NORMAL", 1);
        MOTION_LEVEL_NORMAL = gBMotionLevel2;
        GBMotionLevel gBMotionLevel3 = new GBMotionLevel("MOTION_LEVEL_HIGH", 2);
        MOTION_LEVEL_HIGH = gBMotionLevel3;
        GBMotionLevel[] gBMotionLevelArr = {gBMotionLevel, gBMotionLevel2, gBMotionLevel3};
        $VALUES = gBMotionLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gBMotionLevelArr);
    }

    public static GBMotionLevel valueOf(String str) {
        return (GBMotionLevel) Enum.valueOf(GBMotionLevel.class, str);
    }

    public GBMotionLevel(String str, int i) {
    }
}
