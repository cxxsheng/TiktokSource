package com.bytedance.ug.sdk.luckycat.impl.route;

import O.O;
import X.C1155470g46;
import X.C1156440g5f;
import X.C1160410gC4;
import X.C1529350pn8;
import X.C818870Vxa;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.PreloadConfig;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PreloadPrefetchInterceptor implements LuckyRouteInterceptor {
    public final String TAG = "PreloadPrefetchInterceptor";

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 0;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean isMustBeAwakened() {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean intercept(LuckyRouteRequest luckyRouteRequest) throws Throwable {
        String url;
        String url2;
        String url3 = null;
        if (luckyRouteRequest != null) {
            url = luckyRouteRequest.getUrl();
        } else {
            url = null;
        }
        preloadIfNeed(url);
        if (C818870Vxa.LIZ.LIZJ()) {
            if (luckyRouteRequest == null) {
                url2 = null;
            } else {
                try {
                    url2 = luckyRouteRequest.getUrl();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.rou.pre39", "int", "java/lang/Exception", ProfileManager.VERSION);
                    C1160410gC4.LIZIZ(this.TAG, O.C("Exception:", e.getMessage()));
                    return false;
                }
            }
            Uri uri = Uri.parse(url2);
            if (!TextUtils.isEmpty(uri.getQueryParameter("predefine"))) {
                String str = this.TAG;
                if (luckyRouteRequest != null) {
                    url3 = luckyRouteRequest.getUrl();
                }
                C1160410gC4.LIZJ(str, O.C("enableGameOptRoute, url", url3));
                C1529350pn8.LIZJ(uri, "BDUG_BID");
                return false;
            }
            return false;
        }
        return false;
    }

    private final void preloadIfNeed(String str) throws Throwable {
        JSONObject jSONObject;
        String path;
        try {
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
            luckyCatSettingsManger.getClass();
            Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "fmp_optimize_config");
            if (objLJIIJ instanceof JSONObject) {
                jSONObject = (JSONObject) objLJIIJ;
            } else {
                jSONObject = new JSONObject();
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "LuckyCatSettingsManger.g…OptimizeConfig.toString()");
            C1156440g5f c1156440g5f = (C1156440g5f) new Gson().fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C1156440g5f.class);
            String strLJFF = C1155470g46.LJFF(str);
            if (TextUtils.isEmpty(strLJFF)) {
                path = "";
            } else {
                path = Uri.parse(strLJFF).getPath();
            }
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            if (c1156440g5f.LIZIZ(path) && c1156440g5f.LJI()) {
                PreloadConfig preloadConfigLJIIIZ = c1156440g5f.LJIIIZ(path);
                if (preloadConfigLJIIIZ != null) {
                    ForestLoader forestLoader = ForestLoader.INSTANCE;
                    ForestLoader.preload$default(forestLoader, forestLoader.getDefault(), preloadConfigLJIIIZ, "ug_second_page", null, null, false, 56, null);
                    C1160410gC4.LIZJ(this.TAG, "do preload in router");
                } else {
                    return;
                }
            }
            if (c1156440g5f.LJ() && str != null && c1156440g5f.LIZ(path)) {
                PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(configUrl)");
                prefetchV2.prefetchBySchemaUri(uri, null, "default_bid");
                C1160410gC4.LIZJ(this.TAG, "do prefetch in router");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.rou.pre39", "preifnee", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception: ");
            sb.append(e.getMessage());
            C1160410gC4.LIZIZ("LuckyCatBulletFragment", StringBuilderCache.release(sb));
        }
    }
}
