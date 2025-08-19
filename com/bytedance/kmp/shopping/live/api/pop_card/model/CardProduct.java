package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C368870ERm;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.JsonObject;

@Serializable
/* loaded from: classes54.dex */
public final class CardProduct {
    public static final Companion Companion = new Companion();
    public final CardProductBasic LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final JsonObject LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<CardProduct> serializer() {
            return C368870ERm.LIZ;
        }
    }

    public CardProduct() {
    }

    public CardProduct(int i, CardProductBasic cardProductBasic, String str, Long l, JsonObject jsonObject, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368870ERm.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = cardProductBasic;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = jsonObject;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
    }
}
