package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C368840ERj;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PopCardResponse {
    public static final Companion Companion = new Companion();
    public final PopCardPromotion LIZ;
    public final PopRoomInfo LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Long LJ;

    public static final class Companion {
        public final KSerializer<PopCardResponse> serializer() {
            return C368840ERj.LIZ;
        }
    }

    public PopCardResponse() {
    }

    public PopCardResponse(int i, PopCardPromotion popCardPromotion, PopRoomInfo popRoomInfo, Integer num, String str, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368840ERj.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = popCardPromotion;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = popRoomInfo;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
    }
}
