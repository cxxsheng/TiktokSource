package com.ss.android.ugc.aweme.ml.video.channel.newarch.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class RefreshSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshSource[] $VALUES;
    public static final RefreshSource CACHE;
    public static final RefreshSource CHANNELED_REQ;
    public static final RefreshSource FIRST_REQ;
    public static final RefreshSource NORMAL_REQ;
    public static final RefreshSource UNCONSUMED;

    public static EnumEntries<RefreshSource> getEntries() {
        return $ENTRIES;
    }

    public static RefreshSource[] values() {
        return (RefreshSource[]) $VALUES.clone();
    }

    static {
        RefreshSource refreshSource = new RefreshSource("CACHE", 0);
        CACHE = refreshSource;
        RefreshSource refreshSource2 = new RefreshSource("UNCONSUMED", 1);
        UNCONSUMED = refreshSource2;
        RefreshSource refreshSource3 = new RefreshSource("FIRST_REQ", 2);
        FIRST_REQ = refreshSource3;
        RefreshSource refreshSource4 = new RefreshSource("NORMAL_REQ", 3);
        NORMAL_REQ = refreshSource4;
        RefreshSource refreshSource5 = new RefreshSource("CHANNELED_REQ", 4);
        CHANNELED_REQ = refreshSource5;
        RefreshSource[] refreshSourceArr = {refreshSource, refreshSource2, refreshSource3, refreshSource4, refreshSource5};
        $VALUES = refreshSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshSourceArr);
    }

    public static RefreshSource valueOf(String str) {
        return (RefreshSource) Enum.valueOf(RefreshSource.class, str);
    }

    public RefreshSource(String str, int i) {
    }
}
