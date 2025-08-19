package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode;

import X.C1659660tBJ;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class ShowTiming {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowTiming[] $VALUES;
    public static final ShowTiming COMPLETE_SCROLL;
    public static final C1659660tBJ Companion;
    public static final ShowTiming DEFAULT_DO_NOTHING;
    public static final ShowTiming FIRST_FRAME_RENDER;
    public static final ShowTiming IDLE_AND_SELECTED;
    public static final Lazy<Map<Integer, ShowTiming>> map$delegate;
    public final int value;

    public static EnumEntries<ShowTiming> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShowTiming[] values() {
        return (ShowTiming[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0tBJ] */
    static {
        ShowTiming showTiming = new ShowTiming("DEFAULT_DO_NOTHING", 0, 0);
        DEFAULT_DO_NOTHING = showTiming;
        ShowTiming showTiming2 = new ShowTiming("IDLE_AND_SELECTED", 1, 1);
        IDLE_AND_SELECTED = showTiming2;
        ShowTiming showTiming3 = new ShowTiming("FIRST_FRAME_RENDER", 2, 2);
        FIRST_FRAME_RENDER = showTiming3;
        ShowTiming showTiming4 = new ShowTiming("COMPLETE_SCROLL", 3, 3);
        COMPLETE_SCROLL = showTiming4;
        ShowTiming[] showTimingArr = {showTiming, showTiming2, showTiming3, showTiming4};
        $VALUES = showTimingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showTimingArr);
        Companion = new Object() { // from class: X.0tBJ
        };
        map$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(357));
    }

    public static ShowTiming valueOf(String str) {
        return (ShowTiming) Enum.valueOf(ShowTiming.class, str);
    }

    public ShowTiming(String str, int i, int i2) {
        this.value = i2;
    }
}
