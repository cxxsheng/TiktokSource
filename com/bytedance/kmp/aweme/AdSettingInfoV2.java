package com.bytedance.kmp.aweme;

import X.C367100EKr;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AdSettingInfoV2 {
    public static final Companion Companion = new Companion();
    public final int[] LIZ;
    public final int[] LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<AdSettingInfoV2> serializer() {
            return C367100EKr.LIZ;
        }
    }

    public AdSettingInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public AdSettingInfoV2(int i, int[] iArr, int[] iArr2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367100EKr.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = iArr;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = iArr2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
    }
}
