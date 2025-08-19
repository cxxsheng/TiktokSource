package com.ss.android.ugc.aweme.cmtmanager.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CmtPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CmtPageType[] $VALUES;
    public static final CmtPageType ManagerMain;
    public static final CmtPageType ManagerReply;

    public static EnumEntries<CmtPageType> getEntries() {
        return $ENTRIES;
    }

    public static CmtPageType[] values() {
        return (CmtPageType[]) $VALUES.clone();
    }

    static {
        CmtPageType cmtPageType = new CmtPageType("ManagerMain", 0);
        ManagerMain = cmtPageType;
        CmtPageType cmtPageType2 = new CmtPageType("ManagerReply", 1);
        ManagerReply = cmtPageType2;
        CmtPageType[] cmtPageTypeArr = {cmtPageType, cmtPageType2};
        $VALUES = cmtPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cmtPageTypeArr);
    }

    public static CmtPageType valueOf(String str) {
        return (CmtPageType) Enum.valueOf(CmtPageType.class, str);
    }

    public CmtPageType(String str, int i) {
    }
}
