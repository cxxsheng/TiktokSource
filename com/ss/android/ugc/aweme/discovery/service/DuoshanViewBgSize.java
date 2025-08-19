package com.ss.android.ugc.aweme.discovery.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DuoshanViewBgSize {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DuoshanViewBgSize[] $VALUES;
    public static final DuoshanViewBgSize DEFAULT;
    public static final DuoshanViewBgSize SMALL;

    public static EnumEntries<DuoshanViewBgSize> getEntries() {
        return $ENTRIES;
    }

    public static DuoshanViewBgSize[] values() {
        return (DuoshanViewBgSize[]) $VALUES.clone();
    }

    static {
        DuoshanViewBgSize duoshanViewBgSize = new DuoshanViewBgSize("DEFAULT", 0);
        DEFAULT = duoshanViewBgSize;
        DuoshanViewBgSize duoshanViewBgSize2 = new DuoshanViewBgSize("SMALL", 1);
        SMALL = duoshanViewBgSize2;
        DuoshanViewBgSize[] duoshanViewBgSizeArr = {duoshanViewBgSize, duoshanViewBgSize2};
        $VALUES = duoshanViewBgSizeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(duoshanViewBgSizeArr);
    }

    public static DuoshanViewBgSize valueOf(String str) {
        return (DuoshanViewBgSize) Enum.valueOf(DuoshanViewBgSize.class, str);
    }

    public DuoshanViewBgSize(String str, int i) {
    }
}
