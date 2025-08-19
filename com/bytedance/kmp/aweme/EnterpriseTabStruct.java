package com.bytedance.kmp.aweme;

import X.C366710EJe;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EnterpriseTabStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public static final class Companion {
        public final KSerializer<EnterpriseTabStruct> serializer() {
            return C366710EJe.LIZ;
        }
    }

    public EnterpriseTabStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public EnterpriseTabStruct(int i, String str, Integer num, Boolean bool, String str2, Integer num2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366710EJe.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
    }
}
