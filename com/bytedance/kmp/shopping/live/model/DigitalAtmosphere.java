package com.bytedance.kmp.shopping.live.model;

import X.C0EQZ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DigitalAtmosphere {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final long LIZIZ;
    public final AtmosphereData LIZJ;

    public static final class Companion {
        public final KSerializer<DigitalAtmosphere> serializer() {
            return C0EQZ.LIZ;
        }
    }

    public DigitalAtmosphere() {
    }

    public DigitalAtmosphere(int i, String str, long j, AtmosphereData atmosphereData) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQZ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0L;
        } else {
            this.LIZIZ = j;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = atmosphereData;
        }
    }
}
