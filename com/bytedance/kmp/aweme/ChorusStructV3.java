package com.bytedance.kmp.aweme;

import X.C0ENR;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ChorusStructV3 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final Double LIZJ;
    public final Double LIZLLL;
    public final Double LJ;

    public static final class Companion {
        public final KSerializer<ChorusStructV3> serializer() {
            return C0ENR.LIZ;
        }
    }

    public ChorusStructV3() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public ChorusStructV3(int i, Long l, Long l2, Double d, Double d2, Double d3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ENR.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = d;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = d2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = d3;
        }
    }
}
