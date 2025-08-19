package com.bytedance.kmp.aweme;

import X.C0EKV;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PrivacyInfoStructV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final PrivacyFailInfoStructV2 LIZIZ;

    public static final class Companion {
        public final KSerializer<PrivacyInfoStructV2> serializer() {
            return C0EKV.LIZ;
        }
    }

    public PrivacyInfoStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public PrivacyInfoStructV2(int i, Integer num, PrivacyFailInfoStructV2 privacyFailInfoStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EKV.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = privacyFailInfoStructV2;
        }
    }
}
