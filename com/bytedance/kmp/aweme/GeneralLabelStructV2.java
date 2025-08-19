package com.bytedance.kmp.aweme;

import X.C364040E8x;
import X.C364990ECo;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GeneralLabelStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL;
    public final Integer LIZ;
    public final List<LabelCandidateV2> LIZIZ;
    public final List<LabelCandidateV2> LIZJ;

    public static final class Companion {
        public final KSerializer<GeneralLabelStructV2> serializer() {
            return C364990ECo.LIZ;
        }
    }

    public GeneralLabelStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    static {
        C364040E8x c364040E8x = C364040E8x.LIZ;
        LIZLLL = new KSerializer[]{null, new ArrayListSerializer(c364040E8x), new ArrayListSerializer(c364040E8x)};
    }

    public GeneralLabelStructV2(int i, Integer num, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364990ECo.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
    }
}
