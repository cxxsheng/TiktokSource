package com.bytedance.kmp.aweme;

import X.C0EFL;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ReasonImageInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final String LIZ;
    public final List<String> LIZIZ;

    public static final class Companion {
        public final KSerializer<ReasonImageInfo> serializer() {
            return C0EFL.LIZ;
        }
    }

    public ReasonImageInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ReasonImageInfo(int i, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EFL.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
    }
}
