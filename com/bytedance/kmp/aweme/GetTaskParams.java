package com.bytedance.kmp.aweme;

import X.C0EPK;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GetTaskParams {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Long LIZLLL;
    public final Integer LJ;
    public final Long LJFF;
    public final Integer LJI;
    public final String LJII;

    public static final class Companion {
        public final KSerializer<GetTaskParams> serializer() {
            return C0EPK.LIZ;
        }
    }

    public GetTaskParams() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public GetTaskParams(int i, Integer num, Integer num2, Integer num3, Long l, Integer num4, Long l2, Integer num5, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EPK.LIZIZ);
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
            this.LIZJ = num3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = l2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num5;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str;
        }
    }
}
