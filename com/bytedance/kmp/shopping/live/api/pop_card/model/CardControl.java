package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C0EM6;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CardControl {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final CardControlStrategy LIZIZ;

    public static final class Companion {
        public final KSerializer<CardControl> serializer() {
            return C0EM6.LIZ;
        }
    }

    public CardControl() {
    }

    public CardControl(int i, Long l, CardControlStrategy cardControlStrategy) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EM6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = cardControlStrategy;
        }
    }
}
