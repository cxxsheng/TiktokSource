package com.ss.android.ugc.aweme.ad.feed.summercharge;

import X.C1567480qmd;
import X.C21390518ge;
import X.C21394018hD;
import X.C21410718ju;
import android.content.Context;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PreloadResources;
import com.ss.android.ugc.aweme.feed.model.SummerCharge;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdSummerChargeServiceImpl implements IAdSummerChargeService {
    public static volatile AdSummerChargeServiceImpl LIZIZ;

    public static AdSummerChargeServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (AdSummerChargeServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdSummerChargeServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.summercharge.IAdSummerChargeService
    public final void LIZ(Aweme aweme, String rit) {
        AwemeRawAd awemeRawAdLIZIZ;
        SummerCharge summerCharge;
        PreloadResources preloadResources;
        UrlModel alphaVideoUrl;
        Intrinsics.checkNotNullParameter(rit, "rit");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (summerCharge = awemeRawAdLIZIZ.getSummerCharge()) != null && (preloadResources = summerCharge.getPreloadResources()) != null && (alphaVideoUrl = preloadResources.getAlphaVideoUrl()) != null) {
            List<String> urlList = alphaVideoUrl.getUrlList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ad_rit", rit);
            linkedHashMap.put("AdSummerChargeTraceLogModel", C1567480qmd.LIZ(aweme));
            C21410718ju.LJFF(urlList, linkedHashMap, C21390518ge.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.summercharge.IAdSummerChargeService
    public final void LIZIZ(Context context, Aweme aweme, int i) {
        C21394018hD.LIZ(context, aweme, i);
    }
}
