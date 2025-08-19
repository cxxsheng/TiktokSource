package com.bytedance.kmp.aweme;

import X.C0EC2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LocalExposureStruct {
    public static final Companion Companion = new Companion();
    public final LocalExposureMaskStruct LIZ;
    public final LocalExposureFloatingBarStruct LIZIZ;

    public static final class Companion {
        public final KSerializer<LocalExposureStruct> serializer() {
            return C0EC2.LIZ;
        }
    }

    public LocalExposureStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public LocalExposureStruct(int i, LocalExposureMaskStruct localExposureMaskStruct, LocalExposureFloatingBarStruct localExposureFloatingBarStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EC2.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = localExposureMaskStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = localExposureFloatingBarStruct;
        }
    }
}
