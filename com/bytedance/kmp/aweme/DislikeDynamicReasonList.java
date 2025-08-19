package com.bytedance.kmp.aweme;

import X.C0ECW;
import X.C364410EAi;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class DislikeDynamicReasonList {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, new ArrayListSerializer(C364410EAi.LIZ), null};
    public final String LIZ;
    public final List<DislikeDynamicReasonInfo> LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<DislikeDynamicReasonList> serializer() {
            return C0ECW.LIZ;
        }
    }

    public DislikeDynamicReasonList() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public DislikeDynamicReasonList(int i, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ECW.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
    }
}
