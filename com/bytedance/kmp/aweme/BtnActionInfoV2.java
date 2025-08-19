package com.bytedance.kmp.aweme;

import X.C0EIU;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class BtnActionInfoV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final Integer LIZLLL;

    public static final class Companion {
        public final KSerializer<BtnActionInfoV2> serializer() {
            return C0EIU.LIZ;
        }
    }

    public BtnActionInfoV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public BtnActionInfoV2(int i, Integer num, Integer num2, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EIU.LIZIZ);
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
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num2;
        }
    }
}
