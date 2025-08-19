package com.bytedance.kmp.aweme;

import X.C364560EAx;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class VSearchTagStructV2 {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public static final class Companion {
        public final KSerializer<VSearchTagStructV2> serializer() {
            return C364560EAx.LIZ;
        }
    }

    public VSearchTagStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public VSearchTagStructV2(int i, Boolean bool, Boolean bool2, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364560EAx.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool2;
        }
    }
}
