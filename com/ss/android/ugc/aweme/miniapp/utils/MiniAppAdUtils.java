package com.ss.android.ugc.aweme.miniapp.utils;

import X.C1672940tWj;
import X.C951620alJ;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;

/* loaded from: classes26.dex */
public class MiniAppAdUtils {
    public static String LIZ(Aweme aweme) {
        MiniAppServiceProxy.inst().getService();
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            return "";
        }
        String openUrl = AwemeRawAdExtensions.LIZIZ(aweme).getOpenUrl();
        String microAppUrl = AwemeRawAdExtensions.LIZIZ(aweme).getMicroAppUrl();
        if (BdpApiUtils.isAppBrandSchema(openUrl)) {
            return BdpApiUtils.getAppId(openUrl);
        }
        if (!BdpApiUtils.isAppBrandSchema(microAppUrl)) {
            return "";
        }
        return BdpApiUtils.getAppId(microAppUrl);
    }

    public static int LIZIZ(Aweme aweme) {
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null) {
            return 0;
        }
        String openUrl = AwemeRawAdExtensions.LIZIZ(aweme).getOpenUrl();
        String microAppUrl = AwemeRawAdExtensions.LIZIZ(aweme).getMicroAppUrl();
        if (BdpApiUtils.isAppBrandSchema(openUrl)) {
            return BdpApiUtils.getBdpAppType(openUrl);
        }
        if (!BdpApiUtils.isAppBrandSchema(microAppUrl)) {
            return 0;
        }
        return BdpApiUtils.getBdpAppType(microAppUrl);
    }

    public static boolean LIZJ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return false;
        }
        ImageProductData imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(C1672940tWj.LIZ, aweme);
        String microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl();
        if (imageProductDataLJJ != null) {
            microAppUrl = imageProductDataLJJ.LIZ();
        }
        if (TextUtils.isEmpty(microAppUrl)) {
            microAppUrl = awemeRawAdLIZIZ.getMicroAppUrl();
        }
        if (TextUtils.isEmpty(microAppUrl)) {
            return false;
        }
        C951620alJ.LIZ(0, context);
        MiniAppServiceProxy.inst().getService().openMiniApp(context, BdpApiUtils.appendToAdParams(microAppUrl, aweme, ""), new ExtraParams());
        return true;
    }
}
