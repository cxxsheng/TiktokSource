package com.bytedance.kmp.aweme;

import X.C0EGC;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchPoiCouponConfig {
    public static final Companion Companion = new Companion();
    public final long[] LIZ;
    public final long[] LIZIZ;

    public static final class Companion {
        public final KSerializer<SearchPoiCouponConfig> serializer() {
            return C0EGC.LIZ;
        }
    }

    public SearchPoiCouponConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public SearchPoiCouponConfig(int i, long[] jArr, long[] jArr2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EGC.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = jArr;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = jArr2;
        }
    }
}
