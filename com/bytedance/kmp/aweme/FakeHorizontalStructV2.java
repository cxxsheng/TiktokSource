package com.bytedance.kmp.aweme;

import X.C0EBK;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FakeHorizontalStructV2 {
    public static final Companion Companion = new Companion();
    public final Double LIZ;
    public final Double LIZIZ;
    public final Double LIZJ;
    public final Double LIZLLL;
    public final Boolean LJ;

    public static final class Companion {
        public final KSerializer<FakeHorizontalStructV2> serializer() {
            return C0EBK.LIZ;
        }
    }

    public FakeHorizontalStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public FakeHorizontalStructV2(int i, Double d, Double d2, Double d3, Double d4, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBK.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = d;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = d2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = d3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = d4;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool;
        }
    }
}
