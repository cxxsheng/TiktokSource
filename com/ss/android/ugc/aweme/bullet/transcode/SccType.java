package com.ss.android.ugc.aweme.bullet.transcode;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class SccType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SccType[] $VALUES;
    public static final SccType PAGE;
    public static final SccType PAGE_FORBID;
    public static final SccType PAGE_V2;
    public static final SccType SILENT;

    public static EnumEntries<SccType> getEntries() {
        return $ENTRIES;
    }

    public static SccType[] values() {
        return (SccType[]) $VALUES.clone();
    }

    static {
        SccType sccType = new SccType("SILENT", 0);
        SILENT = sccType;
        SccType sccType2 = new SccType("PAGE", 1);
        PAGE = sccType2;
        SccType sccType3 = new SccType("PAGE_FORBID", 2);
        PAGE_FORBID = sccType3;
        SccType sccType4 = new SccType("PAGE_V2", 3);
        PAGE_V2 = sccType4;
        SccType[] sccTypeArr = {sccType, sccType2, sccType3, sccType4};
        $VALUES = sccTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sccTypeArr);
    }

    public static SccType valueOf(String str) {
        return (SccType) Enum.valueOf(SccType.class, str);
    }

    public SccType(String str, int i) {
    }
}
