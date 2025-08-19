package com.bytedance.kmp.aweme;

import X.C0EAZ;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class XiGuaBaseInfoV2 {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final Long LIZLLL;

    public static final class Companion {
        public final KSerializer<XiGuaBaseInfoV2> serializer() {
            return C0EAZ.LIZ;
        }
    }

    public XiGuaBaseInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public XiGuaBaseInfoV2(int i, Integer num, Long l, Integer num2, Long l2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EAZ.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = l2;
        }
    }
}
