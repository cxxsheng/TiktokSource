package com.bytedance.kmp.aweme;

import X.C367160EKx;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class NeedPointStruct {
    public static final Companion Companion = new Companion();
    public final Integer LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<NeedPointStruct> serializer() {
            return C367160EKx.LIZ;
        }
    }

    public NeedPointStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public NeedPointStruct(int i, Integer num, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367160EKx.LIZIZ);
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
    }
}
