package com.bytedance.kmp.shopping.live.model;

import X.C367980EOb;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ECPopProductInfo {
    public static final Companion Companion = new Companion();
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECPopProductInfo) {
            return CheckNpe.checkEqual(((ECPopProductInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECPopProductInfo:%s,%s,%s", LIZ());
    }

    public static final class Companion {
        public final KSerializer<ECPopProductInfo> serializer() {
            return C367980EOb.LIZ;
        }
    }

    public ECPopProductInfo(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }

    public ECPopProductInfo(int i, long j, long j2, long j3) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, C367980EOb.LIZIZ);
        }
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
