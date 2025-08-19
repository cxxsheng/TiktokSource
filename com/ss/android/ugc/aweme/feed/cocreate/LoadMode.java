package com.ss.android.ugc.aweme.feed.cocreate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class LoadMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadMode[] $VALUES;
    public static final LoadMode AUTHOR;
    public static final LoadMode OTHER;

    public static EnumEntries<LoadMode> getEntries() {
        return $ENTRIES;
    }

    public static LoadMode[] values() {
        return (LoadMode[]) $VALUES.clone();
    }

    static {
        LoadMode loadMode = new LoadMode("AUTHOR", 0);
        AUTHOR = loadMode;
        LoadMode loadMode2 = new LoadMode("OTHER", 1);
        OTHER = loadMode2;
        LoadMode[] loadModeArr = {loadMode, loadMode2};
        $VALUES = loadModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadModeArr);
    }

    public static LoadMode valueOf(String str) {
        return (LoadMode) Enum.valueOf(LoadMode.class, str);
    }

    public LoadMode(String str, int i) {
    }
}
