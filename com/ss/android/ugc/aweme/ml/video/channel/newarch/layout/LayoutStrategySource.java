package com.ss.android.ugc.aweme.ml.video.channel.newarch.layout;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LayoutStrategySource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayoutStrategySource[] $VALUES;
    public static final LayoutStrategySource CACHE;
    public static final LayoutStrategySource LAYOUT;
    public static final LayoutStrategySource OTHERS;

    public static EnumEntries<LayoutStrategySource> getEntries() {
        return $ENTRIES;
    }

    public static LayoutStrategySource[] values() {
        return (LayoutStrategySource[]) $VALUES.clone();
    }

    static {
        LayoutStrategySource layoutStrategySource = new LayoutStrategySource("LAYOUT", 0);
        LAYOUT = layoutStrategySource;
        LayoutStrategySource layoutStrategySource2 = new LayoutStrategySource("CACHE", 1);
        CACHE = layoutStrategySource2;
        LayoutStrategySource layoutStrategySource3 = new LayoutStrategySource("OTHERS", 2);
        OTHERS = layoutStrategySource3;
        LayoutStrategySource[] layoutStrategySourceArr = {layoutStrategySource, layoutStrategySource2, layoutStrategySource3};
        $VALUES = layoutStrategySourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layoutStrategySourceArr);
    }

    public static LayoutStrategySource valueOf(String str) {
        return (LayoutStrategySource) Enum.valueOf(LayoutStrategySource.class, str);
    }

    public LayoutStrategySource(String str, int i) {
    }
}
