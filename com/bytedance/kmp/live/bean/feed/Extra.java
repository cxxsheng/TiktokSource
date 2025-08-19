package com.bytedance.kmp.live.bean.feed;

import X.C372320Ebz;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public class Extra {
    public static final Companion Companion = new Companion();
    public final boolean LIZ;

    public static final class Companion {
        public final KSerializer<Extra> serializer() {
            return C372320Ebz.LIZ;
        }
    }

    public Extra() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public Extra(int i, boolean z) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372320Ebz.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = false;
        } else {
            this.LIZ = z;
        }
    }
}
