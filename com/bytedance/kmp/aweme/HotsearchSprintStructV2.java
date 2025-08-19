package com.bytedance.kmp.aweme;

import X.C0EPA;
import X.C367590EMo;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class HotsearchSprintStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C0EPA.LIZ)};
    public final Integer LIZ;
    public final List<SimpleUserStructV2> LIZIZ;

    public static final class Companion {
        public final KSerializer<HotsearchSprintStructV2> serializer() {
            return C367590EMo.LIZ;
        }
    }

    public HotsearchSprintStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public HotsearchSprintStructV2(int i, Integer num, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367590EMo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
    }
}
