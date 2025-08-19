package com.bytedance.kmp.aweme;

import X.C366730EJg;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DepositServiceInfo {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Long LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<DepositServiceInfo> serializer() {
            return C366730EJg.LIZ;
        }
    }

    public DepositServiceInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public DepositServiceInfo(int i, Boolean bool, Long l, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366730EJg.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
    }
}
