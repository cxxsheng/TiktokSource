package com.ss.android.ugc.aweme.feed.model.hangout;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HangoutClientExtra {
    public volatile CacheType cacheType;
    public volatile int lmCnt;
    public volatile int lmOrder;
    public volatile long localTime;
    public HangoutPublishInfo publishInfo;
    public volatile int sourceType;

    public HangoutClientExtra() {
        this(0, 0L, 31);
    }

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.sourceType), Long.valueOf(this.localTime), Integer.valueOf(this.lmCnt), Integer.valueOf(this.lmOrder), this.cacheType};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HangoutClientExtra) {
            return CheckNpe.checkEqual(((HangoutClientExtra) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HangoutClientExtra:%s,%s,%s,%s,%s", LJ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes17.dex */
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

    public final int LIZIZ() {
        return this.lmCnt;
    }

    public final int LIZJ() {
        return this.lmOrder;
    }

    public final long LIZLLL() {
        return this.localTime;
    }

    public final HangoutPublishInfo LJFF() {
        return this.publishInfo;
    }

    public final int LJI() {
        return this.sourceType;
    }

    public final void LJIIIIZZ(int i) {
        this.lmCnt = i;
    }

    public final void LJIIIZ(int i) {
        this.lmOrder = i;
    }

    public final void LJIIJ(long j) {
        this.localTime = j;
    }

    public final void LJIIJJI(HangoutPublishInfo hangoutPublishInfo) {
        this.publishInfo = hangoutPublishInfo;
    }

    public final void LJIIL(int i) {
        this.sourceType = i;
    }

    public final void LJII(CacheType cacheType) {
        Intrinsics.checkNotNullParameter(cacheType, "<set-?>");
        this.cacheType = cacheType;
    }

    public final void LJIILIIL(HangoutClientExtra hangoutClientExtra) {
        if (hangoutClientExtra == null) {
            return;
        }
        if (hangoutClientExtra.localTime > this.localTime) {
            this.sourceType = hangoutClientExtra.sourceType;
            this.localTime = hangoutClientExtra.localTime;
        }
        if (hangoutClientExtra.lmCnt >= 0) {
            this.lmCnt = hangoutClientExtra.lmCnt;
        }
        if (hangoutClientExtra.lmOrder >= 0) {
            this.lmOrder = hangoutClientExtra.lmOrder;
        }
        if (this.cacheType.getValue() < hangoutClientExtra.cacheType.getValue()) {
            this.cacheType = hangoutClientExtra.cacheType;
        }
        HangoutPublishInfo hangoutPublishInfo = hangoutClientExtra.publishInfo;
        if (hangoutPublishInfo != null) {
            this.publishInfo = hangoutPublishInfo;
        }
    }

    public HangoutClientExtra(int i, long j, int i2) {
        int i3;
        CacheType cacheType;
        i = (i2 & 1) != 0 ? 0 : i;
        j = (i2 & 2) != 0 ? -1L : j;
        if ((i2 & 4) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        int i4 = (i2 & 8) != 0 ? -1 : 0;
        if ((i2 & 16) != 0) {
            cacheType = CacheType.NONE;
        } else {
            cacheType = null;
        }
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        this.sourceType = i;
        this.localTime = j;
        this.lmCnt = i3;
        this.lmOrder = i4;
        this.cacheType = cacheType;
    }
}
