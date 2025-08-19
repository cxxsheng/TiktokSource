package com.bytedance.kmp.aweme;

import X.C366630EIw;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorTextStyleV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public static final class Companion {
        public final KSerializer<AnchorTextStyleV2> serializer() {
            return C366630EIw.LIZ;
        }
    }

    public AnchorTextStyleV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public AnchorTextStyleV2(int i, Integer num, Integer num2, Integer num3, Integer num4, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366630EIw.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num4;
        }
    }
}
