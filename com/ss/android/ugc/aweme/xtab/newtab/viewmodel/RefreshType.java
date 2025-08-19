package com.ss.android.ugc.aweme.xtab.newtab.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class RefreshType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshType[] $VALUES;
    public static final RefreshType FULL;
    public static final RefreshType LOCAL_UPDATE;
    public static final RefreshType REVISIT;
    public static final RefreshType TAB;

    public static EnumEntries<RefreshType> getEntries() {
        return $ENTRIES;
    }

    public static RefreshType[] values() {
        return (RefreshType[]) $VALUES.clone();
    }

    static {
        RefreshType refreshType = new RefreshType("FULL", 0);
        FULL = refreshType;
        RefreshType refreshType2 = new RefreshType("REVISIT", 1);
        REVISIT = refreshType2;
        RefreshType refreshType3 = new RefreshType("LOCAL_UPDATE", 2);
        LOCAL_UPDATE = refreshType3;
        RefreshType refreshType4 = new RefreshType("TAB", 3);
        TAB = refreshType4;
        RefreshType[] refreshTypeArr = {refreshType, refreshType2, refreshType3, refreshType4};
        $VALUES = refreshTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshTypeArr);
    }

    public static RefreshType valueOf(String str) {
        return (RefreshType) Enum.valueOf(RefreshType.class, str);
    }

    public RefreshType(String str, int i) {
    }
}
