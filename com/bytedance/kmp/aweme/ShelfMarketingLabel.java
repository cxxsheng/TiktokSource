package com.bytedance.kmp.aweme;

import X.C0EGU;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ShelfMarketingLabel {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;

    public static final class Companion {
        public final KSerializer<ShelfMarketingLabel> serializer() {
            return C0EGU.LIZ;
        }
    }

    public ShelfMarketingLabel() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public ShelfMarketingLabel(int i, Long l, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EGU.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
    }
}
