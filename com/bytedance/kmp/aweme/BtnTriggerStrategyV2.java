package com.bytedance.kmp.aweme;

import X.C0EIV;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class BtnTriggerStrategyV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final int[] LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final List<String> LIZLLL;
    public final Integer LJ;

    public static final class Companion {
        public final KSerializer<BtnTriggerStrategyV2> serializer() {
            return C0EIV.LIZ;
        }
    }

    public BtnTriggerStrategyV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public BtnTriggerStrategyV2(int i, int[] iArr, Integer num, Integer num2, List list, Integer num3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EIV.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = iArr;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
    }
}
