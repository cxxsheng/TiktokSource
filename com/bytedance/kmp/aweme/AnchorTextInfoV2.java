package com.bytedance.kmp.aweme;

import X.C366610EIu;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AnchorTextInfoV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final AnchorTextStyleV2 LIZIZ;
    public final AnchorTextBackGroundV2 LIZJ;
    public final AnchorPreSeparatorV2 LIZLLL;
    public final Boolean LJ;

    public static final class Companion {
        public final KSerializer<AnchorTextInfoV2> serializer() {
            return C366610EIu.LIZ;
        }
    }

    public AnchorTextInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public AnchorTextInfoV2(int i, String str, AnchorTextStyleV2 anchorTextStyleV2, AnchorTextBackGroundV2 anchorTextBackGroundV2, AnchorPreSeparatorV2 anchorPreSeparatorV2, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366610EIu.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = anchorTextStyleV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = anchorTextBackGroundV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = anchorPreSeparatorV2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool;
        }
    }
}
