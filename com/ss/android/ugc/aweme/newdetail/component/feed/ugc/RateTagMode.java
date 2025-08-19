package com.ss.android.ugc.aweme.newdetail.component.feed.ugc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class RateTagMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RateTagMode[] $VALUES;
    public static final RateTagMode TAG_MODE_CELL;
    public static final RateTagMode TAG_MODE_PIC;

    public static EnumEntries<RateTagMode> getEntries() {
        return $ENTRIES;
    }

    public static RateTagMode[] values() {
        return (RateTagMode[]) $VALUES.clone();
    }

    static {
        RateTagMode rateTagMode = new RateTagMode("TAG_MODE_CELL", 0);
        TAG_MODE_CELL = rateTagMode;
        RateTagMode rateTagMode2 = new RateTagMode("TAG_MODE_PIC", 1);
        TAG_MODE_PIC = rateTagMode2;
        RateTagMode[] rateTagModeArr = {rateTagMode, rateTagMode2};
        $VALUES = rateTagModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rateTagModeArr);
    }

    public static RateTagMode valueOf(String str) {
        return (RateTagMode) Enum.valueOf(RateTagMode.class, str);
    }

    public RateTagMode(String str, int i) {
    }
}
