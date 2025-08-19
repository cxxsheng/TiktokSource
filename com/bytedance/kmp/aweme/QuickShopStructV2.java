package com.bytedance.kmp.aweme;

import X.C0EOH;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class QuickShopStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final QuickShopSecondFloorV2 LIZLLL;

    public static final class Companion {
        public final KSerializer<QuickShopStructV2> serializer() {
            return C0EOH.LIZ;
        }
    }

    public QuickShopStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public QuickShopStructV2(int i, String str, String str2, Boolean bool, QuickShopSecondFloorV2 quickShopSecondFloorV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EOH.LIZIZ);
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
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = quickShopSecondFloorV2;
        }
    }
}
