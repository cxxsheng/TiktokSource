package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C368850ERk;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonObject;

@Serializable
/* loaded from: classes54.dex */
public final class PopCardPromotion {
    public static final Companion Companion = new Companion();
    public final Card LIZ;
    public final JsonObject LIZIZ;

    public static final class Companion {
        public final KSerializer<PopCardPromotion> serializer() {
            return C368850ERk.LIZ;
        }
    }

    public PopCardPromotion() {
    }

    public PopCardPromotion(int i, Card card, JsonObject jsonObject) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368850ERk.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = card;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = jsonObject;
        }
    }
}
