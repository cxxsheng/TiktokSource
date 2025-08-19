package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C0EM7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CardControlStrategyAction {
    public static final Companion Companion = new Companion();
    public final int LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<CardControlStrategyAction> serializer() {
            return C0EM7.LIZ;
        }
    }

    public CardControlStrategyAction() {
        this.LIZ = 2;
    }

    public CardControlStrategyAction(int i, int i2, Long l, String str, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EM7.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? 2 : i2;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
    }
}
