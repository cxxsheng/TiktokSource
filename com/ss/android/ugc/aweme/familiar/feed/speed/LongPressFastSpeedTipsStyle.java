package com.ss.android.ugc.aweme.familiar.feed.speed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LongPressFastSpeedTipsStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LongPressFastSpeedTipsStyle[] $VALUES;
    public static final LongPressFastSpeedTipsStyle BOTTOM;
    public static final LongPressFastSpeedTipsStyle TOP;

    public static EnumEntries<LongPressFastSpeedTipsStyle> getEntries() {
        return $ENTRIES;
    }

    public static LongPressFastSpeedTipsStyle[] values() {
        return (LongPressFastSpeedTipsStyle[]) $VALUES.clone();
    }

    static {
        LongPressFastSpeedTipsStyle longPressFastSpeedTipsStyle = new LongPressFastSpeedTipsStyle("TOP", 0);
        TOP = longPressFastSpeedTipsStyle;
        LongPressFastSpeedTipsStyle longPressFastSpeedTipsStyle2 = new LongPressFastSpeedTipsStyle("BOTTOM", 1);
        BOTTOM = longPressFastSpeedTipsStyle2;
        LongPressFastSpeedTipsStyle[] longPressFastSpeedTipsStyleArr = {longPressFastSpeedTipsStyle, longPressFastSpeedTipsStyle2};
        $VALUES = longPressFastSpeedTipsStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(longPressFastSpeedTipsStyleArr);
    }

    public static LongPressFastSpeedTipsStyle valueOf(String str) {
        return (LongPressFastSpeedTipsStyle) Enum.valueOf(LongPressFastSpeedTipsStyle.class, str);
    }

    public LongPressFastSpeedTipsStyle(String str, int i) {
    }
}
