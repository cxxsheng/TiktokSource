package com.bytedance.kmp.shopping.live.model;

import X.C367910ENu;
import X.C367920ENv;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RequestInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ;
    public final Map<Integer, Request> LIZ;
    public final Map<Integer, Request> LIZIZ;

    public static final class Companion {
        public final KSerializer<RequestInfo> serializer() {
            return C367920ENv.LIZ;
        }
    }

    public RequestInfo() {
    }

    static {
        IntSerializer intSerializer = IntSerializer.INSTANCE;
        C367910ENu c367910ENu = C367910ENu.LIZ;
        LIZJ = new KSerializer[]{new LinkedHashMapSerializer(intSerializer, c367910ENu), new LinkedHashMapSerializer(intSerializer, c367910ENu)};
    }

    public RequestInfo(int i, Map map, Map map2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367920ENv.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = map;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = map2;
        }
    }
}
