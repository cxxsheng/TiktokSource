package com.ss.android.ugc.aweme.playlet.cinema.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PrefetchSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrefetchSource[] $VALUES;
    public static final PrefetchSource FORCE_INSERT;
    public static final PrefetchSource LOAD_MORE;
    public static final PrefetchSource REFRESH;

    public static EnumEntries<PrefetchSource> getEntries() {
        return $ENTRIES;
    }

    public static PrefetchSource[] values() {
        return (PrefetchSource[]) $VALUES.clone();
    }

    static {
        PrefetchSource prefetchSource = new PrefetchSource("REFRESH", 0);
        REFRESH = prefetchSource;
        PrefetchSource prefetchSource2 = new PrefetchSource("LOAD_MORE", 1);
        LOAD_MORE = prefetchSource2;
        PrefetchSource prefetchSource3 = new PrefetchSource("FORCE_INSERT", 2);
        FORCE_INSERT = prefetchSource3;
        PrefetchSource[] prefetchSourceArr = {prefetchSource, prefetchSource2, prefetchSource3};
        $VALUES = prefetchSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(prefetchSourceArr);
    }

    public static PrefetchSource valueOf(String str) {
        return (PrefetchSource) Enum.valueOf(PrefetchSource.class, str);
    }

    public PrefetchSource(String str, int i) {
    }
}
