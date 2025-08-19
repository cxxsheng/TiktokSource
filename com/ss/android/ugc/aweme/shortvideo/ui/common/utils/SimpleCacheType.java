package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SimpleCacheType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SimpleCacheType[] $VALUES;
    public static final SimpleCacheType KEVA;
    public static final SimpleCacheType STATIC;

    public static EnumEntries<SimpleCacheType> getEntries() {
        return $ENTRIES;
    }

    public static SimpleCacheType[] values() {
        return (SimpleCacheType[]) $VALUES.clone();
    }

    static {
        SimpleCacheType simpleCacheType = new SimpleCacheType("STATIC", 0);
        STATIC = simpleCacheType;
        SimpleCacheType simpleCacheType2 = new SimpleCacheType("KEVA", 1);
        KEVA = simpleCacheType2;
        SimpleCacheType[] simpleCacheTypeArr = {simpleCacheType, simpleCacheType2};
        $VALUES = simpleCacheTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(simpleCacheTypeArr);
    }

    public static SimpleCacheType valueOf(String str) {
        return (SimpleCacheType) Enum.valueOf(SimpleCacheType.class, str);
    }

    public SimpleCacheType(String str, int i) {
    }
}
