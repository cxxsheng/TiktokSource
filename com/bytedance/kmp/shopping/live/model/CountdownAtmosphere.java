package com.bytedance.kmp.shopping.live.model;

import X.C0EQX;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CountdownAtmosphere {
    public static final Companion Companion = new Companion();
    public final long LIZ;
    public final long LIZIZ;
    public final AtmosphereData LIZJ;

    public static final class Companion {
        public final KSerializer<CountdownAtmosphere> serializer() {
            return C0EQX.LIZ;
        }
    }

    public CountdownAtmosphere() {
    }

    public CountdownAtmosphere(int i, long j, long j2, AtmosphereData atmosphereData) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQX.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0L;
        } else {
            this.LIZ = j;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0L;
        } else {
            this.LIZIZ = j2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = atmosphereData;
        }
    }
}
