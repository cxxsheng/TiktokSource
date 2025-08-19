package com.bytedance.kmp.aweme;

import X.C0E9J;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PreviewConfigV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Boolean LJFF;

    public static final class Companion {
        public final KSerializer<PreviewConfigV2> serializer() {
            return C0E9J.LIZ;
        }
    }

    public PreviewConfigV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
    }

    public PreviewConfigV2(int i, Boolean bool, Long l, Long l2, Integer num, Integer num2, Boolean bool2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9J.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = bool2;
        }
    }
}
