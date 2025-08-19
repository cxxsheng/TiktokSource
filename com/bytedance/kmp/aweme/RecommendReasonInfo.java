package com.bytedance.kmp.aweme;

import X.C0EJK;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RecommendReasonInfo {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Boolean LIZIZ;
    public final EnhanceExtra LIZJ;

    public static final class Companion {
        public final KSerializer<RecommendReasonInfo> serializer() {
            return C0EJK.LIZ;
        }
    }

    public RecommendReasonInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public RecommendReasonInfo(int i, String str, Boolean bool, EnhanceExtra enhanceExtra) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJK.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = enhanceExtra;
        }
    }
}
