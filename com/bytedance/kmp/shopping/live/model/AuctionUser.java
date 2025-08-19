package com.bytedance.kmp.shopping.live.model;

import X.C367860ENp;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class AuctionUser {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<AuctionUser> serializer() {
            return C367860ENp.LIZ;
        }
    }

    public AuctionUser() {
    }

    public AuctionUser(int i, boolean z, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367860ENp.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = false;
        } else {
            this.LIZ = z;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
    }
}
