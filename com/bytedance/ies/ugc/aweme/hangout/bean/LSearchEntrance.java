package com.bytedance.ies.ugc.aweme.hangout.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LSearchEntrance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LSearchEntrance[] $VALUES;
    public static final LSearchEntrance HangoutTopBar;
    public static final LSearchEntrance LFeedInnerTop;
    public static final LSearchEntrance MiniPageTopIcon;

    public static EnumEntries<LSearchEntrance> getEntries() {
        return $ENTRIES;
    }

    public static LSearchEntrance[] values() {
        return (LSearchEntrance[]) $VALUES.clone();
    }

    static {
        LSearchEntrance lSearchEntrance = new LSearchEntrance("HangoutTopBar", 0);
        HangoutTopBar = lSearchEntrance;
        LSearchEntrance lSearchEntrance2 = new LSearchEntrance("LFeedInnerTop", 1);
        LFeedInnerTop = lSearchEntrance2;
        LSearchEntrance lSearchEntrance3 = new LSearchEntrance("MiniPageTopIcon", 2);
        MiniPageTopIcon = lSearchEntrance3;
        LSearchEntrance[] lSearchEntranceArr = {lSearchEntrance, lSearchEntrance2, lSearchEntrance3};
        $VALUES = lSearchEntranceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lSearchEntranceArr);
    }

    public static LSearchEntrance valueOf(String str) {
        return (LSearchEntrance) Enum.valueOf(LSearchEntrance.class, str);
    }

    public LSearchEntrance(String str, int i) {
    }
}
