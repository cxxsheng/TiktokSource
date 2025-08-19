package com.bytedance.kmp.aweme;

import X.C0EDT;
import X.C367580EMn;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class GofeedBizStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C367580EMn.LIZ)};
    public final String LIZ;
    public final List<MediumVideoBannerStruct> LIZIZ;

    public static final class Companion {
        public final KSerializer<GofeedBizStructV2> serializer() {
            return C0EDT.LIZ;
        }
    }

    public GofeedBizStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public GofeedBizStructV2(int i, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EDT.LIZIZ);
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
