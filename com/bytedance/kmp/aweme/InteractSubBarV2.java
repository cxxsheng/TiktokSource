package com.bytedance.kmp.aweme;

import X.C0EDF;
import X.C0EE0;
import X.C365280EDr;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class InteractSubBarV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C365280EDr.LIZ), new ArrayListSerializer(C0EDF.LIZ)};
    public final List<InteractSubBarContentV2> LIZ;
    public final List<InteractSubBarBtnV2> LIZIZ;

    public static final class Companion {
        public final KSerializer<InteractSubBarV2> serializer() {
            return C0EE0.LIZ;
        }
    }

    public InteractSubBarV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public InteractSubBarV2(int i, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EE0.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list2;
        }
    }
}
