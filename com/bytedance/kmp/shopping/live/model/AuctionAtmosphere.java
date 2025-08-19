package com.bytedance.kmp.shopping.live.model;

import X.C0EQY;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AuctionAtmosphere {
    public static final Companion Companion = new Companion();
    public final CountdownAtmosphere LIZ;
    public final DigitalAtmosphere LIZIZ;

    public static final class Companion {
        public final KSerializer<AuctionAtmosphere> serializer() {
            return C0EQY.LIZ;
        }
    }

    public AuctionAtmosphere() {
    }

    public AuctionAtmosphere(int i, CountdownAtmosphere countdownAtmosphere, DigitalAtmosphere digitalAtmosphere) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQY.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = countdownAtmosphere;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = digitalAtmosphere;
        }
    }
}
