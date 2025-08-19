package com.bytedance.kmp.aweme;

import X.C368630EQo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MarketingLabel {
    public static final Companion Companion = new Companion();
    public final Long LIZ;
    public final MarketingDescription LIZIZ;
    public final SearchMarketingCouponStruct LIZJ;
    public final SearchMarketingCouponStruct LIZLLL;
    public final MarketingDescription LJ;

    public static final class Companion {
        public final KSerializer<MarketingLabel> serializer() {
            return C368630EQo.LIZ;
        }
    }

    public MarketingLabel() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public MarketingLabel(int i, Long l, MarketingDescription marketingDescription, SearchMarketingCouponStruct searchMarketingCouponStruct, SearchMarketingCouponStruct searchMarketingCouponStruct2, MarketingDescription marketingDescription2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368630EQo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = marketingDescription;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = searchMarketingCouponStruct;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = searchMarketingCouponStruct2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = marketingDescription2;
        }
    }
}
