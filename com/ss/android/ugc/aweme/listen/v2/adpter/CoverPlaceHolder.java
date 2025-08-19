package com.ss.android.ugc.aweme.listen.v2.adpter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CoverPlaceHolder {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoverPlaceHolder[] $VALUES;
    public static final CoverPlaceHolder FIRST;
    public static final CoverPlaceHolder LAST;

    public static EnumEntries<CoverPlaceHolder> getEntries() {
        return $ENTRIES;
    }

    public static CoverPlaceHolder[] values() {
        return (CoverPlaceHolder[]) $VALUES.clone();
    }

    static {
        CoverPlaceHolder coverPlaceHolder = new CoverPlaceHolder("FIRST", 0);
        FIRST = coverPlaceHolder;
        CoverPlaceHolder coverPlaceHolder2 = new CoverPlaceHolder("LAST", 1);
        LAST = coverPlaceHolder2;
        CoverPlaceHolder[] coverPlaceHolderArr = {coverPlaceHolder, coverPlaceHolder2};
        $VALUES = coverPlaceHolderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coverPlaceHolderArr);
    }

    public static CoverPlaceHolder valueOf(String str) {
        return (CoverPlaceHolder) Enum.valueOf(CoverPlaceHolder.class, str);
    }

    public CoverPlaceHolder(String str, int i) {
    }
}
