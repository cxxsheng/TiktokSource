package com.bytedance.kmp.shopping.live.model;

import X.C367910ENu;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class Request {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL;
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final ECV2DelayParam LIZJ;

    public static final class Companion {
        public final KSerializer<Request> serializer() {
            return C367910ENu.LIZ;
        }
    }

    public Request() {
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LIZLLL = new KSerializer[]{null, new LinkedHashMapSerializer(stringSerializer, stringSerializer), null};
    }

    public Request(int i, String str, Map map, ECV2DelayParam eCV2DelayParam) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367910ENu.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = map;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = eCV2DelayParam;
        }
    }
}
