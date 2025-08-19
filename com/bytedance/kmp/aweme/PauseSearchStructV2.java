package com.bytedance.kmp.aweme;

import X.C364350EAc;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class PauseSearchStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null};
    public final String LIZ;
    public final List<String> LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<PauseSearchStructV2> serializer() {
            return C364350EAc.LIZ;
        }
    }

    public PauseSearchStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public PauseSearchStructV2(int i, Integer num, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364350EAc.LIZIZ);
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
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
    }
}
