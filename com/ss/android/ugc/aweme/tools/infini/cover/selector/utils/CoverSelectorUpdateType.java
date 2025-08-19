package com.ss.android.ugc.aweme.tools.infini.cover.selector.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class CoverSelectorUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoverSelectorUpdateType[] $VALUES;
    public static final CoverSelectorUpdateType ALBUM;
    public static final CoverSelectorUpdateType INIT;
    public static final CoverSelectorUpdateType SCROLL;

    public static EnumEntries<CoverSelectorUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static CoverSelectorUpdateType[] values() {
        return (CoverSelectorUpdateType[]) $VALUES.clone();
    }

    static {
        CoverSelectorUpdateType coverSelectorUpdateType = new CoverSelectorUpdateType("ALBUM", 0);
        ALBUM = coverSelectorUpdateType;
        CoverSelectorUpdateType coverSelectorUpdateType2 = new CoverSelectorUpdateType("SCROLL", 1);
        SCROLL = coverSelectorUpdateType2;
        CoverSelectorUpdateType coverSelectorUpdateType3 = new CoverSelectorUpdateType("INIT", 2);
        INIT = coverSelectorUpdateType3;
        CoverSelectorUpdateType[] coverSelectorUpdateTypeArr = {coverSelectorUpdateType, coverSelectorUpdateType2, coverSelectorUpdateType3};
        $VALUES = coverSelectorUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coverSelectorUpdateTypeArr);
    }

    public static CoverSelectorUpdateType valueOf(String str) {
        return (CoverSelectorUpdateType) Enum.valueOf(CoverSelectorUpdateType.class, str);
    }

    public CoverSelectorUpdateType(String str, int i) {
    }
}
