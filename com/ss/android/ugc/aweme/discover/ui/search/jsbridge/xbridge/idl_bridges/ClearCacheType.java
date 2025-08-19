package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges;

import X.C0UJY;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ClearCacheType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClearCacheType[] $VALUES;
    public static final ClearCacheType ALL;
    public static final ClearCacheType CURRENT;
    public static final C0UJY Companion;
    public static final ClearCacheType UNKNOWN;
    public final int value;

    public static EnumEntries<ClearCacheType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ClearCacheType[] values() {
        return (ClearCacheType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0UJY] */
    static {
        ClearCacheType clearCacheType = new ClearCacheType("UNKNOWN", 0, 0);
        UNKNOWN = clearCacheType;
        ClearCacheType clearCacheType2 = new ClearCacheType("CURRENT", 1, 1);
        CURRENT = clearCacheType2;
        ClearCacheType clearCacheType3 = new ClearCacheType("ALL", 2, 2);
        ALL = clearCacheType3;
        ClearCacheType[] clearCacheTypeArr = {clearCacheType, clearCacheType2, clearCacheType3};
        $VALUES = clearCacheTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clearCacheTypeArr);
        Companion = new Object() { // from class: X.0UJY
        };
    }

    public static ClearCacheType valueOf(String str) {
        return (ClearCacheType) Enum.valueOf(ClearCacheType.class, str);
    }

    public ClearCacheType(String str, int i, int i2) {
        this.value = i2;
    }
}
