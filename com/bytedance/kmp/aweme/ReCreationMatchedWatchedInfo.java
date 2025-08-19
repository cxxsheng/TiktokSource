package com.bytedance.kmp.aweme;

import X.C368730EQy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ReCreationMatchedWatchedInfo {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;

    public static final class Companion {
        public final KSerializer<ReCreationMatchedWatchedInfo> serializer() {
            return C368730EQy.LIZ;
        }
    }

    public ReCreationMatchedWatchedInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public ReCreationMatchedWatchedInfo(int i, Long l, Long l2, Long l3, Long l4) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368730EQy.LIZIZ);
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
            this.LIZJ = l3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l4;
        }
    }
}
