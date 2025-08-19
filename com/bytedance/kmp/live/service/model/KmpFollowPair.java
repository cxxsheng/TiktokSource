package com.bytedance.kmp.live.service.model;

import X.C958510awQ;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class KmpFollowPair {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public int LIZIZ;

    public static final class Companion {
        public final KSerializer<KmpFollowPair> serializer() {
            return C958510awQ.LIZ;
        }
    }

    public KmpFollowPair() {
        this.LIZ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public KmpFollowPair(int i, int i2, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C958510awQ.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
    }
}
