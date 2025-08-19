package com.bytedance.kmp.aweme;

import X.C365700EFh;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiDouDiscountStructV2 {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final AwemeSearchStructV2 LIZIZ;
    public final PoiDouDiscountRankInfoStructV2 LIZJ;

    public static final class Companion {
        public final KSerializer<PoiDouDiscountStructV2> serializer() {
            return C365700EFh.LIZ;
        }
    }

    public PoiDouDiscountStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public PoiDouDiscountStructV2(int i, String str, AwemeSearchStructV2 awemeSearchStructV2, PoiDouDiscountRankInfoStructV2 poiDouDiscountRankInfoStructV2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365700EFh.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = awemeSearchStructV2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = poiDouDiscountRankInfoStructV2;
        }
    }
}
