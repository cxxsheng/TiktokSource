package com.bytedance.kmp.aweme;

import X.C368160EOt;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class CollectTrendsV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL;
    public final Long LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;

    public static final class Companion {
        public final KSerializer<CollectTrendsV2> serializer() {
            return C368160EOt.LIZ;
        }
    }

    public CollectTrendsV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LIZLLL = new KSerializer[]{null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer)};
    }

    public CollectTrendsV2(int i, Long l, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368160EOt.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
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
