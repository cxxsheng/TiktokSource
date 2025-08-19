package com.bytedance.kmp.aweme;

import X.C0EPE;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ProductMemberStruct {
    public static final Companion Companion = new Companion();
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Boolean LJ;

    public static final class Companion {
        public final KSerializer<ProductMemberStruct> serializer() {
            return C0EPE.LIZ;
        }
    }

    public ProductMemberStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public ProductMemberStruct(int i, Boolean bool, Boolean bool2, Long l, Long l2, Boolean bool3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EPE.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = bool;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = bool3;
        }
    }
}
