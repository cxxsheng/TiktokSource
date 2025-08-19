package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FirstFetchMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FirstFetchMode[] $VALUES;
    public static final FirstFetchMode CUSTOM;
    public static final FirstFetchMode ON_RESUMED;
    public static final FirstFetchMode ON_VIEW_CREATED;

    public static EnumEntries<FirstFetchMode> getEntries() {
        return $ENTRIES;
    }

    public static FirstFetchMode[] values() {
        return (FirstFetchMode[]) $VALUES.clone();
    }

    static {
        FirstFetchMode firstFetchMode = new FirstFetchMode("ON_VIEW_CREATED", 0);
        ON_VIEW_CREATED = firstFetchMode;
        FirstFetchMode firstFetchMode2 = new FirstFetchMode("ON_RESUMED", 1);
        ON_RESUMED = firstFetchMode2;
        FirstFetchMode firstFetchMode3 = new FirstFetchMode("CUSTOM", 2);
        CUSTOM = firstFetchMode3;
        FirstFetchMode[] firstFetchModeArr = {firstFetchMode, firstFetchMode2, firstFetchMode3};
        $VALUES = firstFetchModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(firstFetchModeArr);
    }

    public static FirstFetchMode valueOf(String str) {
        return (FirstFetchMode) Enum.valueOf(FirstFetchMode.class, str);
    }

    public FirstFetchMode(String str, int i) {
    }
}
