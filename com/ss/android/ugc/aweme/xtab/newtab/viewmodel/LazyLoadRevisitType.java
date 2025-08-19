package com.ss.android.ugc.aweme.xtab.newtab.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class LazyLoadRevisitType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LazyLoadRevisitType[] $VALUES;
    public static final LazyLoadRevisitType DISPATCH_DATA;
    public static final LazyLoadRevisitType REQUEST;

    public static EnumEntries<LazyLoadRevisitType> getEntries() {
        return $ENTRIES;
    }

    public static LazyLoadRevisitType[] values() {
        return (LazyLoadRevisitType[]) $VALUES.clone();
    }

    static {
        LazyLoadRevisitType lazyLoadRevisitType = new LazyLoadRevisitType("REQUEST", 0);
        REQUEST = lazyLoadRevisitType;
        LazyLoadRevisitType lazyLoadRevisitType2 = new LazyLoadRevisitType("DISPATCH_DATA", 1);
        DISPATCH_DATA = lazyLoadRevisitType2;
        LazyLoadRevisitType[] lazyLoadRevisitTypeArr = {lazyLoadRevisitType, lazyLoadRevisitType2};
        $VALUES = lazyLoadRevisitTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lazyLoadRevisitTypeArr);
    }

    public static LazyLoadRevisitType valueOf(String str) {
        return (LazyLoadRevisitType) Enum.valueOf(LazyLoadRevisitType.class, str);
    }

    public LazyLoadRevisitType(String str, int i) {
    }
}
