package com.bytedance.kmp.aweme;

import X.C366050EGq;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiCouponAttrStruct {
    public static final Companion Companion = new Companion();
    public final PoiFullReductionStruct LIZ;
    public final PoiDirectReductionStruct LIZIZ;

    public static final class Companion {
        public final KSerializer<PoiCouponAttrStruct> serializer() {
            return C366050EGq.LIZ;
        }
    }

    public PoiCouponAttrStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public PoiCouponAttrStruct(int i, PoiFullReductionStruct poiFullReductionStruct, PoiDirectReductionStruct poiDirectReductionStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366050EGq.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = poiFullReductionStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = poiDirectReductionStruct;
        }
    }
}
