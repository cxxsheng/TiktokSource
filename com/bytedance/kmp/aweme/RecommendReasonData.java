package com.bytedance.kmp.aweme;

import X.C364750EBq;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RecommendReasonData {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final RecommendReasonInteractDataV2 LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<RecommendReasonData> serializer() {
            return C364750EBq.LIZ;
        }
    }

    public RecommendReasonData() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public RecommendReasonData(int i, Boolean bool, Boolean bool2, RecommendReasonInteractDataV2 recommendReasonInteractDataV2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364750EBq.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = recommendReasonInteractDataV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
    }
}
