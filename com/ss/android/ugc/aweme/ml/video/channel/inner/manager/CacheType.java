package com.ss.android.ugc.aweme.ml.video.channel.inner.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class CacheType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheType[] $VALUES;
    public static final CacheType Horizontal;
    public static final CacheType Normal;

    public static EnumEntries<CacheType> getEntries() {
        return $ENTRIES;
    }

    public static CacheType[] values() {
        return (CacheType[]) $VALUES.clone();
    }

    static {
        CacheType cacheType = new CacheType("Horizontal", 0);
        Horizontal = cacheType;
        CacheType cacheType2 = new CacheType("Normal", 1);
        Normal = cacheType2;
        CacheType[] cacheTypeArr = {cacheType, cacheType2};
        $VALUES = cacheTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheTypeArr);
    }

    public static CacheType valueOf(String str) {
        return (CacheType) Enum.valueOf(CacheType.class, str);
    }

    public CacheType(String str, int i) {
    }
}
