package com.bytedance.kmp.aweme;

import X.C0EPO;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Tip {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final PushTip LIZIZ;
    public final PublishGuideTip LIZJ;

    public static final class Companion {
        public final KSerializer<Tip> serializer() {
            return C0EPO.LIZ;
        }
    }

    public Tip() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public Tip(int i, Integer num, PushTip pushTip, PublishGuideTip publishGuideTip) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EPO.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = pushTip;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = publishGuideTip;
        }
    }
}
