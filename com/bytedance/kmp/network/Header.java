package com.bytedance.kmp.network;

import X.C372920Ecx;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Header {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public String LIZIZ;

    public static final class Companion {
        public final KSerializer<Header> serializer() {
            return C372920Ecx.LIZ;
        }
    }

    public Header() {
        this.LIZ = "";
        this.LIZIZ = "";
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public Header(int i, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372920Ecx.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = "";
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = "";
        } else {
            this.LIZIZ = str2;
        }
    }
}
