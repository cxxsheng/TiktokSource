package com.bytedance.kmp.aweme;

import X.C0EI6;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class PoiTrackParams {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final int[] LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<PoiTrackParams> serializer() {
            return C0EI6.LIZ;
        }
    }

    public PoiTrackParams() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public PoiTrackParams(int i, int[] iArr, List list, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EI6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = iArr;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
    }
}
