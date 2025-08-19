package com.bytedance.kmp.aweme;

import X.C364530EAu;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class PauseModalInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(StringSerializer.INSTANCE), null, null};
    public final List<String> LIZ;
    public final PauseSearchStructV2 LIZIZ;
    public final Integer LIZJ;

    public static final class Companion {
        public final KSerializer<PauseModalInfoV2> serializer() {
            return C364530EAu.LIZ;
        }
    }

    public PauseModalInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public PauseModalInfoV2(int i, List list, PauseSearchStructV2 pauseSearchStructV2, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364530EAu.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = pauseSearchStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
    }
}
