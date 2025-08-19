package com.bytedance.kmp.performance;

import X.C0EQQ;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FirstFrameModeData {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FirstFrameModeData) {
            return CheckNpe.checkEqual(((FirstFrameModeData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FirstFrameModeData:%s,%s,%s", LIZ());
    }

    public static final class Companion {
        public final KSerializer<FirstFrameModeData> serializer() {
            return C0EQQ.LIZ;
        }
    }

    public FirstFrameModeData(int i, String str, String str2, long j) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, C0EQQ.LIZIZ);
        }
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
    }
}
