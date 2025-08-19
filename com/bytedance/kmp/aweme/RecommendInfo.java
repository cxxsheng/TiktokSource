package com.bytedance.kmp.aweme;

import X.C0EDY;
import X.C365050ECu;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RecommendInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C365050ECu.LIZ)};
    public final String LIZ;
    public final List<RecommendDetail> LIZIZ;

    public static final class Companion {
        public final KSerializer<RecommendInfo> serializer() {
            return C0EDY.LIZ;
        }
    }

    public RecommendInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public RecommendInfo(int i, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EDY.LIZIZ);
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
    }
}
