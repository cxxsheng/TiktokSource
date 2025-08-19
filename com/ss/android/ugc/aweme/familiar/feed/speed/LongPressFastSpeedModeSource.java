package com.ss.android.ugc.aweme.familiar.feed.speed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LongPressFastSpeedModeSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressFastSpeedModeSource[] $VALUES;
    public static final LongPressFastSpeedModeSource LONG_PRESS_FAST_MODE;
    public static final LongPressFastSpeedModeSource LONG_PRESS_PLAY_MODAL;

    public static EnumEntries<LongPressFastSpeedModeSource> getEntries() {
        return $ENTRIES;
    }

    public static LongPressFastSpeedModeSource[] values() {
        return (LongPressFastSpeedModeSource[]) $VALUES.clone();
    }

    static {
        LongPressFastSpeedModeSource longPressFastSpeedModeSource = new LongPressFastSpeedModeSource("LONG_PRESS_FAST_MODE", 0);
        LONG_PRESS_FAST_MODE = longPressFastSpeedModeSource;
        LongPressFastSpeedModeSource longPressFastSpeedModeSource2 = new LongPressFastSpeedModeSource("LONG_PRESS_PLAY_MODAL", 1);
        LONG_PRESS_PLAY_MODAL = longPressFastSpeedModeSource2;
        LongPressFastSpeedModeSource[] longPressFastSpeedModeSourceArr = {longPressFastSpeedModeSource, longPressFastSpeedModeSource2};
        $VALUES = longPressFastSpeedModeSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressFastSpeedModeSourceArr);
    }

    public static LongPressFastSpeedModeSource valueOf(String str) {
        return (LongPressFastSpeedModeSource) Enum.valueOf(LongPressFastSpeedModeSource.class, str);
    }

    public LongPressFastSpeedModeSource(String str, int i) {
    }
}
