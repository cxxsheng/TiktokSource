package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C368860ERl;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;

@Serializable
/* loaded from: classes54.dex */
public final class CardEventParam {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ;
    public final Map<String, String> LIZ;
    public final JsonObject LIZIZ;

    public static final class Companion {
        public final KSerializer<CardEventParam> serializer() {
            return C368860ERl.LIZ;
        }
    }

    public CardEventParam() {
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LIZJ = new KSerializer[]{new LinkedHashMapSerializer(stringSerializer, stringSerializer), null};
    }

    public CardEventParam(int i, Map map, JsonObject jsonObject) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368860ERl.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = map;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = jsonObject;
        }
    }
}
