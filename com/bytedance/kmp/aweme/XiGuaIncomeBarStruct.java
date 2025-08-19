package com.bytedance.kmp.aweme;

import X.C0EAQ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class XiGuaIncomeBarStruct {
    public static final Companion Companion = new Companion();
    public final Double LIZ;
    public final String LIZIZ;
    public final Long LIZJ;

    public static final class Companion {
        public final KSerializer<XiGuaIncomeBarStruct> serializer() {
            return C0EAQ.LIZ;
        }
    }

    public XiGuaIncomeBarStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public XiGuaIncomeBarStruct(int i, Double d, String str, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EAQ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = d;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
    }
}
