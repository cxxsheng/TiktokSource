package com.bytedance.kmp.aweme;

import X.C0ECM;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ImpressionStructV2 {
    public static final Companion Companion = new Companion();
    public final long[] LIZ;
    public final long[] LIZIZ;
    public final long[] LIZJ;
    public final long[] LIZLLL;
    public final long[] LJ;

    public static final class Companion {
        public final KSerializer<ImpressionStructV2> serializer() {
            return C0ECM.LIZ;
        }
    }

    public ImpressionStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public ImpressionStructV2(int i, long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, long[] jArr5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ECM.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = jArr;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = jArr2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = jArr3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = jArr4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = jArr5;
        }
    }
}
