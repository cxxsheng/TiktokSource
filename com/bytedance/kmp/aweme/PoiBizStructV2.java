package com.bytedance.kmp.aweme;

import X.C366780EJl;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiBizStructV2 {
    public static final Companion Companion = new Companion();
    public final PoiDouDiscountStructV2 LIZ;
    public final Boolean LIZIZ;
    public final PoiAwemeTagRateInfoStructV2 LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;
    public final PoiServiceButtonStruct LJFF;
    public final PoiLynxStruct LJI;
    public final PoiSpuStruct LJII;
    public final PoiAwemeTagRateCardStruct LJIIIIZZ;
    public final NearbyTradingDecisionInfo LJIIIZ;
    public final PoiBubbleInItemDetail LJIIJ;
    public final PoiRankSimpleEntry LJIIJJI;
    public final PoiMapStruct LJIIL;
    public final SpuAnchorReviewStruct LJIILIIL;
    public final PoiDouDiscountItemStruct LJIILJJIL;
    public final PoiKeyuserFeedGuideStruct LJIILL;
    public final NearbyHotRankPoiStruct LJIILLIIL;

    public static final class Companion {
        public final KSerializer<PoiBizStructV2> serializer() {
            return C366780EJl.LIZ;
        }
    }

    public PoiBizStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
    }

    public PoiBizStructV2(int i, PoiDouDiscountStructV2 poiDouDiscountStructV2, Boolean bool, PoiAwemeTagRateInfoStructV2 poiAwemeTagRateInfoStructV2, Boolean bool2, String str, PoiServiceButtonStruct poiServiceButtonStruct, PoiLynxStruct poiLynxStruct, PoiSpuStruct poiSpuStruct, PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct, NearbyTradingDecisionInfo nearbyTradingDecisionInfo, PoiBubbleInItemDetail poiBubbleInItemDetail, PoiRankSimpleEntry poiRankSimpleEntry, PoiMapStruct poiMapStruct, SpuAnchorReviewStruct spuAnchorReviewStruct, PoiDouDiscountItemStruct poiDouDiscountItemStruct, PoiKeyuserFeedGuideStruct poiKeyuserFeedGuideStruct, NearbyHotRankPoiStruct nearbyHotRankPoiStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366780EJl.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = poiDouDiscountStructV2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = bool;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = poiAwemeTagRateInfoStructV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = poiServiceButtonStruct;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = poiLynxStruct;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = poiSpuStruct;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = poiAwemeTagRateCardStruct;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = nearbyTradingDecisionInfo;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = poiBubbleInItemDetail;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = poiRankSimpleEntry;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = poiMapStruct;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = spuAnchorReviewStruct;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = poiDouDiscountItemStruct;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = poiKeyuserFeedGuideStruct;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = nearbyHotRankPoiStruct;
        }
    }
}
