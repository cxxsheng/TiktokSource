package com.ss.android.ugc.aweme.familiar.feed.speed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class LongPressFastSpeedLockOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressFastSpeedLockOrientation[] $VALUES;
    public static final LongPressFastSpeedLockOrientation SWIPE_DOWN;
    public static final LongPressFastSpeedLockOrientation SWIPE_UP;

    public static EnumEntries<LongPressFastSpeedLockOrientation> getEntries() {
        return $ENTRIES;
    }

    public static LongPressFastSpeedLockOrientation[] values() {
        return (LongPressFastSpeedLockOrientation[]) $VALUES.clone();
    }

    static {
        LongPressFastSpeedLockOrientation longPressFastSpeedLockOrientation = new LongPressFastSpeedLockOrientation("SWIPE_DOWN", 0);
        SWIPE_DOWN = longPressFastSpeedLockOrientation;
        LongPressFastSpeedLockOrientation longPressFastSpeedLockOrientation2 = new LongPressFastSpeedLockOrientation("SWIPE_UP", 1);
        SWIPE_UP = longPressFastSpeedLockOrientation2;
        LongPressFastSpeedLockOrientation[] longPressFastSpeedLockOrientationArr = {longPressFastSpeedLockOrientation, longPressFastSpeedLockOrientation2};
        $VALUES = longPressFastSpeedLockOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressFastSpeedLockOrientationArr);
    }

    public static LongPressFastSpeedLockOrientation valueOf(String str) {
        return (LongPressFastSpeedLockOrientation) Enum.valueOf(LongPressFastSpeedLockOrientation.class, str);
    }

    public LongPressFastSpeedLockOrientation(String str, int i) {
    }
}
