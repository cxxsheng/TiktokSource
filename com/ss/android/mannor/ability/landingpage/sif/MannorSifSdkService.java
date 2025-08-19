package com.ss.android.mannor.ability.landingpage.sif;

import X.AbstractC1544910qCE;
import X.C1542410q8C;
import X.C1558210qXg;
import X.C190B;
import X.C21505118z8;
import X.InterfaceC1542170q7o;
import X.InterfaceC1542290q80;
import X.InterfaceC1565920qk7;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.sif.Sif;
import com.bytedance.android.sif.initializer.SifBuilder;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.mannor.ability.landingpage.LandingPageResourceLoader;
import com.ss.android.mannor_data.route.AdRouterParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS968S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class MannorSifSdkService implements InterfaceC1565920qk7 {
    private final SifLoaderBuilder configLoaderBuilder(SifLoaderBuilder sifLoaderBuilder) {
        C21505118z8.LIZ.LIZ();
        return sifLoaderBuilder;
    }

    private final Bundle buildLynxParams(AdRouterParams adRouterParams) {
        AdRouterParams.LynxData lynxData;
        List<String> geckoChannel;
        Bundle bundleBuildCommonWebParams = buildCommonWebParams(adRouterParams);
        if (bundleBuildCommonWebParams == null) {
            bundleBuildCommonWebParams = new Bundle();
        }
        bundleBuildCommonWebParams.putBoolean("hide_nav_bar", true);
        bundleBuildCommonWebParams.putBoolean("hide_status_bar", false);
        bundleBuildCommonWebParams.putBoolean("bundle_nav_bar_status_padding", true);
        String str = null;
        if (adRouterParams != null && (lynxData = adRouterParams.getLynxData()) != null && (geckoChannel = lynxData.getGeckoChannel()) != null) {
            str = (String) CollectionsKt___CollectionsKt.first((List) geckoChannel);
        }
        bundleBuildCommonWebParams.putString("lynx_channel_name", str);
        bundleBuildCommonWebParams.putBoolean("is_lynx_landing_page", true);
        bundleBuildCommonWebParams.putBoolean("bundle_show_download_status_bar", true);
        return bundleBuildCommonWebParams;
    }

    @Override // X.InterfaceC1565920qk7
    public void init(C1558210qXg c1558210qXg) {
        C190B c190bLIZ;
        C1558210qXg c1558210qXg2;
        C1558210qXg c1558210qXg3;
        if (c1558210qXg != null && c1558210qXg.LIZ != null) {
            SifLogger.d("Sif-", "MannorSifSdkService init sif");
            Lazy<Sif> lazy = Sif.LIZIZ;
            SifBuilder sifBuilder = new SifBuilder();
            sifBuilder.LIZ = new InterfaceC1542290q80() { // from class: X.0qXh
                @Override // X.InterfaceC1542290q80
                public final void geckoNeedAppLog() {
                }

                @Override // X.InterfaceC1542290q80
                public final void geckoNeedServerMonitor() {
                }
            };
            Function3<String, String, Context, InterfaceC1542170q7o> function3 = LandingPageResourceLoader.LIZ;
            String str = c1558210qXg.LIZIZ;
            if (str == null) {
                str = "";
            }
            String str2 = c1558210qXg.LIZJ;
            Application application = c1558210qXg.LIZ;
            if (application == null) {
                return;
            }
            InterfaceC1542170q7o resourceLoadDepend = function3.invoke(str, str2, application);
            Intrinsics.checkNotNullParameter(resourceLoadDepend, "resourceLoadDepend");
            sifBuilder.LJII = resourceLoadDepend;
            sifBuilder.LJIIJJI = false;
            C1542410q8C.LIZ(sifBuilder);
            C21505118z8 c21505118z8 = C21505118z8.LIZ;
            C190B c190bLIZ2 = c21505118z8.LIZ();
            if ((c190bLIZ2 == null || (c1558210qXg3 = c190bLIZ2.LIZLLL) == null || c1558210qXg3.LIZLLL == null) && (c190bLIZ = c21505118z8.LIZ()) != null && (c1558210qXg2 = c190bLIZ.LIZLLL) != null) {
                c1558210qXg2.LIZLLL = new ALambdaS968S0100000_31(this, 8);
            }
        }
    }

    private final String appendLynxSchema(AdRouterParams adRouterParams) throws JSONException {
        if (adRouterParams == null) {
            return "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(adRouterParams.getLynxData().getLynxSchema()).buildUpon();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("siteId", adRouterParams.getLynxData().getSiteId());
        jSONObject.put("adId", adRouterParams.getCommonData().getAdId());
        jSONObject.put("creativeId", String.valueOf(adRouterParams.getCommonData().getCreativeId()));
        jSONObject.put("logExtra", adRouterParams.getCommonData().getLogExtra());
        jSONObject.put("webUrl", adRouterParams.getWebUrlData().getWebUrl());
        jSONObject.put("pageData", adRouterParams.getLynxData().getNativeSiteAdInfo());
        jSONObject.put("appData", adRouterParams.getLynxData().getAppData());
        jSONObject.put("hideReport", 1);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …, 1)\n        }.toString()");
        builderBuildUpon.appendQueryParameter("lynx_landing_page_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        builderBuildUpon.appendQueryParameter("lynx_landing_page_title", adRouterParams.getWebUrlData().getWebTitle());
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "urlBuilder.toString()");
        return string;
    }

    private final Bundle buildCommonWebParams(AdRouterParams adRouterParams) {
        boolean z;
        if (adRouterParams == null) {
            return new Bundle();
        }
        Intent intent = new Intent();
        intent.putExtra("bundle_download_app_log_extra", adRouterParams.getCommonData().getLogExtra());
        intent.putExtra("ad_id", adRouterParams.getCommonData().getAdId());
        intent.putExtra("creative_id", adRouterParams.getCommonData().getCreativeId());
        intent.putExtra("bundle_web_url", adRouterParams.getWebUrlData().getWebUrl());
        intent.putExtra("bundle_web_title", adRouterParams.getWebUrlData().getWebTitle());
        intent.putExtra("ad_type", adRouterParams.getCommonData().getAdType());
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(adRouterParams.getDownloadData().getDownloadUrl())) {
            intent.putExtra("bundle_download_url", adRouterParams.getDownloadData().getDownloadUrl());
            intent.putExtra("bundle_download_app_name", adRouterParams.getDownloadData().getAppName());
            intent.putExtra("bundle_is_from_app_ad", true);
            intent.putExtra("bundle_download_app_icon", adRouterParams.getDownloadData().getAppIcon());
            intent.putExtra(Constants.PACKAGE_NAME, adRouterParams.getDownloadData().getPackageName());
            intent.putExtra("bundle_app_ad_event", adRouterParams.getDownloadData().getAppAdEventTag());
        }
        Integer numValueOf = Integer.valueOf(adRouterParams.getCommonData().getSplashSlideAnimType());
        if (numValueOf.intValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            intent.putExtra("bundle_slide_anim_type", numValueOf.intValue());
        }
        Integer numValueOf2 = Integer.valueOf(adRouterParams.getCommonData().getOutAnimType());
        if (numValueOf2.intValue() != 0) {
            intent.putExtra("bundle_out_anim_type", numValueOf2.intValue());
        }
        return intent.getExtras();
    }

    public final boolean tryHandleLynx(AdRouterParams adRouterParams, final Context context) {
        String lynxSchema;
        AdRouterParams.LynxData lynxData;
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        AdRouterParams.LynxData lynxData2 = null;
        if (adRouterParams != null && (lynxData = adRouterParams.getLynxData()) != null) {
            lynxSchema = lynxData.getLynxSchema();
        } else {
            lynxSchema = null;
        }
        if (loaderUtil.isNotNullOrEmpty(lynxSchema)) {
            if (adRouterParams != null) {
                lynxData2 = adRouterParams.getLynxData();
            }
            SifLogger.d("Sif-", Intrinsics.stringPlus("tryHandleLynx: lynxData = ", lynxData2));
            SifLoaderBuilder sifLoaderBuilder = new SifLoaderBuilder(appendLynxSchema(adRouterParams), new AbstractC1544910qCE() { // from class: X.0qXd
                @Override // X.InterfaceC1541730q76
                public final Context getContext() {
                    return context;
                }
            });
            sifLoaderBuilder.LIZJ = buildLynxParams(adRouterParams);
            Lazy<Sif> lazy = Sif.LIZIZ;
            configLoaderBuilder(sifLoaderBuilder);
            C1542410q8C.LIZIZ(sifLoaderBuilder);
            return true;
        }
        return false;
    }

    public final boolean tryHandleWeb(AdRouterParams adRouterParams, final Context context) {
        String webUrl;
        AdRouterParams.WebUrlData webUrlData;
        AdRouterParams.WebUrlData webUrlData2;
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        String webUrl2 = null;
        if (adRouterParams != null && (webUrlData2 = adRouterParams.getWebUrlData()) != null) {
            webUrl2 = webUrlData2.getWebUrl();
        }
        if (loaderUtil.isNotNullOrEmpty(webUrl2)) {
            SifLogger.d("Sif-", "tryHandleWeb");
            if (adRouterParams == null || (webUrlData = adRouterParams.getWebUrlData()) == null || (webUrl = webUrlData.getWebUrl()) == null) {
                webUrl = "";
            }
            SifLoaderBuilder sifLoaderBuilder = new SifLoaderBuilder(webUrl, new AbstractC1544910qCE() { // from class: X.0qXe
                @Override // X.InterfaceC1541730q76
                public final Context getContext() {
                    return context;
                }
            });
            sifLoaderBuilder.LIZJ = buildCommonWebParams(adRouterParams);
            Lazy<Sif> lazy = Sif.LIZIZ;
            configLoaderBuilder(sifLoaderBuilder);
            C1542410q8C.LIZIZ(sifLoaderBuilder);
            return true;
        }
        return false;
    }
}
