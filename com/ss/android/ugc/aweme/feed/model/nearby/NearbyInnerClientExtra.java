package com.ss.android.ugc.aweme.feed.model.nearby;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyInnerClientExtra {
    public volatile CacheType cacheType;
    public volatile long localTime;

    public NearbyInnerClientExtra() {
        this(0);
    }

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.localTime), this.cacheType};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyInnerClientExtra) {
            return CheckNpe.checkEqual(((NearbyInnerClientExtra) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyInnerClientExtra:%s,%s", LIZJ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CacheType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CacheType[] $VALUES;
        public static final CacheType INNER_CACHE_CONSUMED;
        public static final CacheType INNER_CACHE_UNCONSUMED;
        public static final CacheType NONE;
        public final int value;

        public static EnumEntries<CacheType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CacheType[] values() {
            return (CacheType[]) $VALUES.clone();
        }

        static {
            CacheType cacheType = new CacheType("NONE", 0, 0);
            NONE = cacheType;
            CacheType cacheType2 = new CacheType("INNER_CACHE_UNCONSUMED", 1, 1);
            INNER_CACHE_UNCONSUMED = cacheType2;
            CacheType cacheType3 = new CacheType("INNER_CACHE_CONSUMED", 2, 2);
            INNER_CACHE_CONSUMED = cacheType3;
            CacheType[] cacheTypeArr = {cacheType, cacheType2, cacheType3};
            $VALUES = cacheTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cacheTypeArr);
        }

        public static CacheType valueOf(String str) {
            return (CacheType) Enum.valueOf(CacheType.class, str);
        }

        public CacheType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final CacheType LIZ() {
        return this.cacheType;
    }

    public final long LIZIZ() {
        return this.localTime;
    }

    public final void LJ(long j) {
        this.localTime = j;
    }

    public final void LIZLLL(CacheType cacheType) {
        Intrinsics.checkNotNullParameter(cacheType, "<set-?>");
        this.cacheType = cacheType;
    }

    public NearbyInnerClientExtra(int i) {
        CacheType cacheType = CacheType.NONE;
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        this.localTime = -1L;
        this.cacheType = cacheType;
    }
}
