package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C0EM5;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CardControlStrategy {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final CardControlStrategyLoop LIZIZ;
    public final CardControlStrategyAction LIZJ;

    public static final class Companion {
        public final KSerializer<CardControlStrategy> serializer() {
            return C0EM5.LIZ;
        }
    }

    public CardControlStrategy() {
    }

    public CardControlStrategy(int i, Long l, CardControlStrategyLoop cardControlStrategyLoop, CardControlStrategyAction cardControlStrategyAction) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EM5.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = cardControlStrategyLoop;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = cardControlStrategyAction;
        }
    }
}
