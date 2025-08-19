package com.ss.android.ugc.aweme.ad.container.profile.delegate;

import X.C1550290qKu;
import X.C1550300qKv;
import X.C1550530qLI;
import X.C1554120qR5;
import X.InterfaceC1554110qR4;
import X.InterfaceC1569490qps;
import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.AdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.pad.IAdProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdConsultExperiment;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdProfilePageDelegate implements IAdProfilePageDelegate {
    public static volatile AdProfilePageDelegate LIZ;

    public static AdProfilePageDelegate LIZIZ() {
        if (LIZ == null) {
            synchronized (AdProfilePageDelegate.class) {
                if (LIZ == null) {
                    LIZ = new AdProfilePageDelegate();
                }
            }
        }
        return LIZ;
    }

    public static IAdProfilePageDelegate LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdProfilePageDelegate.class, false);
        if (serviceFromMap != null) {
            return (IAdProfilePageDelegate) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.pad.IAdProfilePageDelegate
    public final InterfaceC1569490qps LJLLL(String str) {
        if (C1550530qLI.LIZ(str)) {
            return new C1550300qKv();
        }
        return new C1550290qKu();
    }

    public static String LIZJ(Aweme aweme) {
        int size;
        List<ImageUrlStruct> list = aweme.images;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        ImageProductData imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(size - 1, aweme);
        if (imageProductDataLJJ == null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ == null) {
                return null;
            }
            return awemeRawAdLIZIZ.getWebUrl();
        }
        String strLIZLLL = imageProductDataLJJ.LIZLLL();
        if (strLIZLLL == null) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 == null) {
                return null;
            }
            return awemeRawAdLIZIZ2.getWebUrl();
        }
        return strLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.pad.IAdProfilePageDelegate
    public final String LJLLLLLL(Aweme aweme, String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String strLIZJ;
        String lynxScheme = null;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return null;
        }
        if (CommonAdDataBaseUtils.LJJJJJL(str2) && SearchAdConsultExperiment.LIZ(aweme, str) && !TextUtils.isEmpty(awemeRawAdLIZIZ.getConsultUrl())) {
            return awemeRawAdLIZIZ.getConsultUrl();
        }
        IAdLandPageService iAdLandPageServiceLIZ = AdLandPageServiceImpl.LIZ();
        if (iAdLandPageServiceLIZ.getAdLynxLandPageUtils().LIZIZ(awemeRawAdLIZIZ)) {
            NativeSiteConfig nativeSiteConfig = awemeRawAdLIZIZ.getNativeSiteConfig();
            if (nativeSiteConfig != null) {
                lynxScheme = nativeSiteConfig.getLynxScheme();
            }
            Uri.Builder builderBuildUpon = Uri.parse(lynxScheme).buildUpon();
            JsonObject jsonObjectLIZ = AdLandPageServiceImpl.LIZ().getAdLynxLandPageUtils().LIZ(awemeRawAdLIZIZ);
            if (awemeRawAdLIZIZ.getQponLandingLightUrl() != null || awemeRawAdLIZIZ.getRealUserProfileAdType() > 0 || AdContainerService.LJIL().LJIJ().LIZLLL(aweme) || awemeRawAdLIZIZ.getProfileWithWebview() == 4) {
                jsonObjectLIZ.addProperty("hideNavBar", (Number) 1);
            }
            String string = jsonObjectLIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            InterfaceC1554110qR4 adLynxLandPageUtils = iAdLandPageServiceLIZ.getAdLynxLandPageUtils();
            Intrinsics.checkNotNull(builderBuildUpon);
            C1554120qR5 c1554120qR5 = new C1554120qR5();
            c1554120qR5.LIZIZ(awemeRawAdLIZIZ, string);
            adLynxLandPageUtils.LIZLLL(builderBuildUpon, c1554120qR5);
            return builderBuildUpon.toString();
        }
        if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getAuthorUrl()) && !TextUtils.isEmpty(str) && str != null) {
            if ((r1 = str.hashCode()) != 109526449) {
                strLIZJ = awemeRawAdLIZIZ.getAuthorUrl();
            } else {
                strLIZJ = LIZJ(aweme);
            }
        } else {
            strLIZJ = LIZJ(aweme);
        }
        return AdRouterHandlerDepend.INSTANCE.LJIIIIZZ(strLIZJ, awemeRawAdLIZIZ.getCreativeIdStr());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    @Override // com.ss.android.ugc.aweme.ad.container.api.pad.IAdProfilePageDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle LJLLLL(com.ss.android.ugc.aweme.feed.model.Aweme r17, android.content.Context r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.container.profile.delegate.AdProfilePageDelegate.LJLLLL(com.ss.android.ugc.aweme.feed.model.Aweme, android.content.Context, java.lang.String):android.os.Bundle");
    }
}
