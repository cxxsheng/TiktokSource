package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C368880ERn;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class Card {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJI;
    public final String LIZ;
    public final Map<String, JsonElement> LIZIZ;
    public final Map<String, JsonElement> LIZJ;
    public final CardControl LIZLLL;
    public final CardProduct LJ;
    public final CardEventParam LJFF;

    public static final class Companion {
        public final KSerializer<Card> serializer() {
            return C368880ERn.LIZ;
        }
    }

    public Card() {
        this.LIZJ = new LinkedHashMap();
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        JsonElementSerializer jsonElementSerializer = JsonElementSerializer.INSTANCE;
        LJI = new KSerializer[]{null, new LinkedHashMapSerializer(stringSerializer, jsonElementSerializer), new LinkedHashMapSerializer(stringSerializer, jsonElementSerializer), null, null, null};
    }

    public Card(int i, String str, Map map, Map map2, CardControl cardControl, CardProduct cardProduct, CardEventParam cardEventParam) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368880ERn.LIZIZ);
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
            this.LIZJ = new LinkedHashMap();
        } else {
            this.LIZJ = map2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = cardControl;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = cardProduct;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = cardEventParam;
        }
    }
}
