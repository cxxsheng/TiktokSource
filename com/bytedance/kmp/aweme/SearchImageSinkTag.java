package com.bytedance.kmp.aweme;

import X.C368570EQi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SearchImageSinkTag {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final SpuActivityStruct LIZIZ;
    public final String LIZJ;
    public final MarketingLabel LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<SearchImageSinkTag> serializer() {
            return C368570EQi.LIZ;
        }
    }

    public SearchImageSinkTag() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public SearchImageSinkTag(int i, Long l, SpuActivityStruct spuActivityStruct, String str, MarketingLabel marketingLabel, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368570EQi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = spuActivityStruct;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = marketingLabel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
    }
}
