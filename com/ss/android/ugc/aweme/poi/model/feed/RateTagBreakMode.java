package com.ss.android.ugc.aweme.poi.model.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RateTagBreakMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RateTagBreakMode[] $VALUES;
    public static final RateTagBreakMode BREAK_MODE_END;
    public static final RateTagBreakMode BREAK_MODE_MIDDLE;
    public static final RateTagBreakMode BREAK_MODE_START;
    public final int mode;

    public static EnumEntries<RateTagBreakMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static RateTagBreakMode[] values() {
        return (RateTagBreakMode[]) $VALUES.clone();
    }

    static {
        RateTagBreakMode rateTagBreakMode = new RateTagBreakMode("BREAK_MODE_END", 0, 0);
        BREAK_MODE_END = rateTagBreakMode;
        RateTagBreakMode rateTagBreakMode2 = new RateTagBreakMode("BREAK_MODE_START", 1, 1);
        BREAK_MODE_START = rateTagBreakMode2;
        RateTagBreakMode rateTagBreakMode3 = new RateTagBreakMode("BREAK_MODE_MIDDLE", 2, 2);
        BREAK_MODE_MIDDLE = rateTagBreakMode3;
        RateTagBreakMode[] rateTagBreakModeArr = {rateTagBreakMode, rateTagBreakMode2, rateTagBreakMode3};
        $VALUES = rateTagBreakModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rateTagBreakModeArr);
    }

    public static RateTagBreakMode valueOf(String str) {
        return (RateTagBreakMode) Enum.valueOf(RateTagBreakMode.class, str);
    }

    public RateTagBreakMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
