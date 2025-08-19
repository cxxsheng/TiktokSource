package com.ss.android.ugc.aweme.shortvideo.record;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class Ratio {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Ratio[] $VALUES;
    public static final Ratio RATIO_1_TO_1;
    public static final Ratio RATIO_3_TO_4;
    public static final Ratio RATIO_9_TO_16;

    public static EnumEntries<Ratio> getEntries() {
        return $ENTRIES;
    }

    public static Ratio[] values() {
        return (Ratio[]) $VALUES.clone();
    }

    static {
        Ratio ratio = new Ratio("RATIO_1_TO_1", 0);
        RATIO_1_TO_1 = ratio;
        Ratio ratio2 = new Ratio("RATIO_3_TO_4", 1);
        RATIO_3_TO_4 = ratio2;
        Ratio ratio3 = new Ratio("RATIO_9_TO_16", 2);
        RATIO_9_TO_16 = ratio3;
        Ratio[] ratioArr = {ratio, ratio2, ratio3};
        $VALUES = ratioArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ratioArr);
    }

    public static Ratio valueOf(String str) {
        return (Ratio) Enum.valueOf(Ratio.class, str);
    }

    public Ratio(String str, int i) {
    }
}
