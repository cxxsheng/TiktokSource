package com.ss.android.ugc.aweme.ad.locallife;

import X.C1036200cxj;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.locallife.IFeedAdsLocalLifeMobService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class FeedAdsLocalLifeMobServiceImpl implements IFeedAdsLocalLifeMobService {
    public static volatile FeedAdsLocalLifeMobServiceImpl LIZ;

    public static FeedAdsLocalLifeMobServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (FeedAdsLocalLifeMobServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedAdsLocalLifeMobServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IFeedAdsLocalLifeMobService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAdsLocalLifeMobService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAdsLocalLifeMobService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.locallife.IFeedAdsLocalLifeMobService
    public final void LIZ(Aweme aweme) {
        IPoiService iPoiServiceLLJJJJLIIL;
        if (aweme != null && aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null && (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) != null) {
            String strLIZIZ = C1036200cxj.LIZIZ(aweme);
            String strLJJLIIIJLJLI = iPoiServiceLLJJJJLIIL.LJJLIIIJLJLI(null, strLIZIZ);
            if (strLJJLIIIJLJLI == null) {
                strLJJLIIIJLJLI = "";
            }
            if (iPoiServiceLLJJJJLIIL.LJJLIIIJL(strLIZIZ) && StringUtilsKt.isNonNullOrEmpty(strLJJLIIIJLJLI) && !Intrinsics.areEqual(strLJJLIIIJLJLI, "mix_point")) {
                C1036200cxj.LIZLLL(aweme, "draw_ad", "poi_point_show", strLJJLIIIJLJLI);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.locallife.IFeedAdsLocalLifeMobService
    public final void LIZIZ(Aweme aweme) {
        IPoiService iPoiServiceLLJJJJLIIL;
        if (aweme != null && aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null && (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) != null) {
            String strLIZIZ = C1036200cxj.LIZIZ(aweme);
            String strLJLJJLL = iPoiServiceLLJJJJLIIL.LJLJJLL(strLIZIZ);
            if (strLJLJJLL == null) {
                strLJLJJLL = "";
            }
            if (iPoiServiceLLJJJJLIIL.LJJLIIIJL(strLIZIZ) && StringUtilsKt.isNonNullOrEmpty(strLJLJJLL) && !Intrinsics.areEqual(strLJLJJLL, "mix_point")) {
                C1036200cxj.LIZLLL(aweme, "comment_ad", "comment_poi_show", strLJLJJLL);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.locallife.IFeedAdsLocalLifeMobService
    public final void LIZJ(Aweme aweme) {
        IPoiService iPoiServiceLLJJJJLIIL;
        if (aweme != null && aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null && (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) != null) {
            String strLIZ = C1036200cxj.LIZ(aweme);
            String strLJLJJLL = iPoiServiceLLJJJJLIIL.LJLJJLL(strLIZ);
            if (strLJLJJLL == null) {
                strLJLJJLL = "";
            }
            if (iPoiServiceLLJJJJLIIL.LJJLIIIJL(strLIZ) && StringUtilsKt.isNonNullOrEmpty(strLJLJJLL) && !Intrinsics.areEqual(strLJLJJLL, "mix_point")) {
                C1036200cxj.LIZJ(aweme, "comment_ad", "comment_poi_show", strLJLJJLL);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.locallife.IFeedAdsLocalLifeMobService
    public final void LIZLLL(Aweme aweme) {
        IPoiService iPoiServiceLLJJJJLIIL;
        if (aweme != null && aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null && (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) != null) {
            String strLIZ = C1036200cxj.LIZ(aweme);
            String strLJJLIIIJLJLI = iPoiServiceLLJJJJLIIL.LJJLIIIJLJLI(null, strLIZ);
            if (strLJJLIIIJLJLI == null) {
                strLJJLIIIJLJLI = "";
            }
            if (iPoiServiceLLJJJJLIIL.LJJLIIIJL(strLIZ) && StringUtilsKt.isNonNullOrEmpty(strLJJLIIIJLJLI) && !Intrinsics.areEqual(strLJJLIIIJLJLI, "mix_point")) {
                C1036200cxj.LIZJ(aweme, "draw_ad", "poi_point_show", strLJJLIIIJLJLI);
            }
        }
    }
}
