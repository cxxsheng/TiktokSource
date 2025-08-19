package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.C1659640tBH;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class CleanTiming {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CleanTiming[] $VALUES;
    public static final C1659640tBH Companion;
    public static final CleanTiming DEFAULT_DO_NOTHING;
    public static final CleanTiming GONE_WHEN_ANIM_END;
    public static final CleanTiming GONE_WHEN_SCROLL_START;
    public static final CleanTiming GONE_WHEN_SETTLING;
    public static final Lazy<Map<Integer, CleanTiming>> map$delegate;
    public final int value;

    public static EnumEntries<CleanTiming> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CleanTiming[] values() {
        return (CleanTiming[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0tBH] */
    static {
        CleanTiming cleanTiming = new CleanTiming("DEFAULT_DO_NOTHING", 0, 0);
        DEFAULT_DO_NOTHING = cleanTiming;
        CleanTiming cleanTiming2 = new CleanTiming("GONE_WHEN_SCROLL_START", 1, 1);
        GONE_WHEN_SCROLL_START = cleanTiming2;
        CleanTiming cleanTiming3 = new CleanTiming("GONE_WHEN_SETTLING", 2, 2);
        GONE_WHEN_SETTLING = cleanTiming3;
        CleanTiming cleanTiming4 = new CleanTiming("GONE_WHEN_ANIM_END", 3, 3);
        GONE_WHEN_ANIM_END = cleanTiming4;
        CleanTiming[] cleanTimingArr = {cleanTiming, cleanTiming2, cleanTiming3, cleanTiming4};
        $VALUES = cleanTimingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cleanTimingArr);
        Companion = new Object() { // from class: X.0tBH
        };
        map$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(338));
    }

    public static CleanTiming valueOf(String str) {
        return (CleanTiming) Enum.valueOf(CleanTiming.class, str);
    }

    public CleanTiming(String str, int i, int i2) {
        this.value = i2;
    }
}
