package com.bytedance.kmp.aweme;

import X.C0EBT;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelatedVideoInfoV2 {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<RelatedVideoInfoV2> serializer() {
            return C0EBT.LIZ;
        }
    }

    public RelatedVideoInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public RelatedVideoInfoV2(int i, Long l, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EBT.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
    }
}
