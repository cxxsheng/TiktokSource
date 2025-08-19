package com.bytedance.kmp.aweme;

import X.C0ECX;
import X.C364330EAa;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class InteractCardStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, null, new ArrayListSerializer(C0ECX.LIZ)};
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<InteractCardWordV2> LIZLLL;

    public static final class Companion {
        public final KSerializer<InteractCardStructV2> serializer() {
            return C364330EAa.LIZ;
        }
    }

    public InteractCardStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public InteractCardStructV2(int i, Integer num, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364330EAa.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
    }
}
