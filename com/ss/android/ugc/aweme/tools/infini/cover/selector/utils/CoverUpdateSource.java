package com.ss.android.ugc.aweme.tools.infini.cover.selector.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CoverUpdateSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoverUpdateSource[] $VALUES;
    public static final CoverUpdateSource ON_RESTORE_COVER_SELECTOR_STATUS;
    public static final CoverUpdateSource ON_TOUCH_CLICK_UP;
    public static final CoverUpdateSource ON_TOUCH_DOWN;
    public static final CoverUpdateSource ON_TOUCH_MOVE;
    public static final CoverUpdateSource ON_TOUCH_SCROLL_UP;

    public static EnumEntries<CoverUpdateSource> getEntries() {
        return $ENTRIES;
    }

    public static CoverUpdateSource[] values() {
        return (CoverUpdateSource[]) $VALUES.clone();
    }

    static {
        CoverUpdateSource coverUpdateSource = new CoverUpdateSource("ON_TOUCH_DOWN", 0);
        ON_TOUCH_DOWN = coverUpdateSource;
        CoverUpdateSource coverUpdateSource2 = new CoverUpdateSource("ON_TOUCH_SCROLL_UP", 1);
        ON_TOUCH_SCROLL_UP = coverUpdateSource2;
        CoverUpdateSource coverUpdateSource3 = new CoverUpdateSource("ON_TOUCH_MOVE", 2);
        ON_TOUCH_MOVE = coverUpdateSource3;
        CoverUpdateSource coverUpdateSource4 = new CoverUpdateSource("ON_TOUCH_CLICK_UP", 3);
        ON_TOUCH_CLICK_UP = coverUpdateSource4;
        CoverUpdateSource coverUpdateSource5 = new CoverUpdateSource("ON_RESTORE_COVER_SELECTOR_STATUS", 4);
        ON_RESTORE_COVER_SELECTOR_STATUS = coverUpdateSource5;
        CoverUpdateSource[] coverUpdateSourceArr = {coverUpdateSource, coverUpdateSource2, coverUpdateSource3, coverUpdateSource4, coverUpdateSource5};
        $VALUES = coverUpdateSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coverUpdateSourceArr);
    }

    public static CoverUpdateSource valueOf(String str) {
        return (CoverUpdateSource) Enum.valueOf(CoverUpdateSource.class, str);
    }

    public CoverUpdateSource(String str, int i) {
    }
}
