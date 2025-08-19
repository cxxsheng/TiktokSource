package com.ss.android.ugc.aweme.ml.video.channel.newarch.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class LoadMoreSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadMoreSource[] $VALUES;
    public static final LoadMoreSource FIRST_REQ;
    public static final LoadMoreSource NORMAL_REQ;

    public static EnumEntries<LoadMoreSource> getEntries() {
        return $ENTRIES;
    }

    public static LoadMoreSource[] values() {
        return (LoadMoreSource[]) $VALUES.clone();
    }

    static {
        LoadMoreSource loadMoreSource = new LoadMoreSource("FIRST_REQ", 0);
        FIRST_REQ = loadMoreSource;
        LoadMoreSource loadMoreSource2 = new LoadMoreSource("NORMAL_REQ", 1);
        NORMAL_REQ = loadMoreSource2;
        LoadMoreSource[] loadMoreSourceArr = {loadMoreSource, loadMoreSource2};
        $VALUES = loadMoreSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadMoreSourceArr);
    }

    public static LoadMoreSource valueOf(String str) {
        return (LoadMoreSource) Enum.valueOf(LoadMoreSource.class, str);
    }

    public LoadMoreSource(String str, int i) {
    }
}
