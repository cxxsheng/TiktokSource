package com.ss.android.ugc.aweme.shortvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MaxDurationTip {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MaxDurationTip[] $VALUES;
    public static final MaxDurationTip MUSIC;
    public static final MaxDurationTip NONE;
    public static final MaxDurationTip VIDEO;

    public static EnumEntries<MaxDurationTip> getEntries() {
        return $ENTRIES;
    }

    public static MaxDurationTip[] values() {
        return (MaxDurationTip[]) $VALUES.clone();
    }

    static {
        MaxDurationTip maxDurationTip = new MaxDurationTip("MUSIC", 0);
        MUSIC = maxDurationTip;
        MaxDurationTip maxDurationTip2 = new MaxDurationTip("VIDEO", 1);
        VIDEO = maxDurationTip2;
        MaxDurationTip maxDurationTip3 = new MaxDurationTip("NONE", 2);
        NONE = maxDurationTip3;
        MaxDurationTip[] maxDurationTipArr = {maxDurationTip, maxDurationTip2, maxDurationTip3};
        $VALUES = maxDurationTipArr;
        $ENTRIES = EnumEntriesKt.enumEntries(maxDurationTipArr);
    }

    public static MaxDurationTip valueOf(String str) {
        return (MaxDurationTip) Enum.valueOf(MaxDurationTip.class, str);
    }

    public MaxDurationTip(String str, int i) {
    }
}
