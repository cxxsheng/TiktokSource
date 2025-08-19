package com.bytedance.android.shopping.anchorv3.dualstream.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class LoadSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadSource[] $VALUES;
    public static final LoadSource FIRST_LOAD;
    public static final LoadSource LOAD_MORE;
    public static final LoadSource REFRESH;

    public static EnumEntries<LoadSource> getEntries() {
        return $ENTRIES;
    }

    public static LoadSource[] values() {
        return (LoadSource[]) $VALUES.clone();
    }

    static {
        LoadSource loadSource = new LoadSource("FIRST_LOAD", 0);
        FIRST_LOAD = loadSource;
        LoadSource loadSource2 = new LoadSource("LOAD_MORE", 1);
        LOAD_MORE = loadSource2;
        LoadSource loadSource3 = new LoadSource("REFRESH", 2);
        REFRESH = loadSource3;
        LoadSource[] loadSourceArr = {loadSource, loadSource2, loadSource3};
        $VALUES = loadSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadSourceArr);
    }

    public static LoadSource valueOf(String str) {
        return (LoadSource) Enum.valueOf(LoadSource.class, str);
    }

    public LoadSource(String str, int i) {
    }
}
