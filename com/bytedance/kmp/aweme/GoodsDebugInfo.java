package com.bytedance.kmp.aweme;

import X.C0ELQ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GoodsDebugInfo {
    public static final Companion Companion = new Companion();
    public final ProductDebugInfo LIZ;
    public final ShopDebugInfo LIZIZ;
    public final AwemeDebugInfo LIZJ;
    public final CardProtocolType LIZLLL;

    public static final class Companion {
        public final KSerializer<GoodsDebugInfo> serializer() {
            return C0ELQ.LIZ;
        }
    }

    public GoodsDebugInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public GoodsDebugInfo(int i, ProductDebugInfo productDebugInfo, ShopDebugInfo shopDebugInfo, AwemeDebugInfo awemeDebugInfo, CardProtocolType cardProtocolType) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELQ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = productDebugInfo;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = shopDebugInfo;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = awemeDebugInfo;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = cardProtocolType;
        }
    }
}
