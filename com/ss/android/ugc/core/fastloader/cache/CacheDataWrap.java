package com.ss.android.ugc.core.fastloader.cache;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class CacheDataWrap {
    public Object LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CacheDataWrap) {
            return CheckNpe.checkEqual(((CacheDataWrap) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheDataWrap:%s,%s,%s,%s", LIZ());
    }

    public final Object getResponse() {
        return this.LIZ;
    }

    public CacheDataWrap(long j, Object obj, String str, String dataClass) {
        Intrinsics.checkNotNullParameter(dataClass, "dataClass");
        this.LIZ = obj;
        this.LIZIZ = str;
        this.LIZJ = dataClass;
        this.LIZLLL = j;
    }
}
