package com.bytedance.kmp.aweme;

import X.C366700EJd;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class BrandTabStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Boolean LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<BrandTabStruct> serializer() {
            return C366700EJd.LIZ;
        }
    }

    public BrandTabStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public BrandTabStruct(int i, Boolean bool, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366700EJd.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
    }
}
