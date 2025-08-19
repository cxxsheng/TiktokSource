package com.bytedance.kmp.aweme;

import X.C0EOP;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchCardBtmStruct {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final SearchCardBcmStruct LIZIZ;
    public final SearchCardAreaBtmStruct LIZJ;

    public static final class Companion {
        public final KSerializer<SearchCardBtmStruct> serializer() {
            return C0EOP.LIZ;
        }
    }

    public SearchCardBtmStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public SearchCardBtmStruct(int i, String str, SearchCardBcmStruct searchCardBcmStruct, SearchCardAreaBtmStruct searchCardAreaBtmStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EOP.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = searchCardBcmStruct;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = searchCardAreaBtmStruct;
        }
    }
}
