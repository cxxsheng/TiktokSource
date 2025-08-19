package com.bytedance.ug.sdk.luckydog.base.utils;

import X.AnonymousClass1515;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ug.sdk.luckydog.base.routemonitor.TinyPopUpInterceptor;
import com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig;
import com.bytedance.ug.sdk.route.LuckyRoute;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;

/* loaded from: classes37.dex */
public final class RootUtils {
    public static void LIZ() {
        LuckyRoute.registerInterceptor(new LuckyRouteInterceptor() { // from class: com.bytedance.ug.sdk.luckydog.base.utils.RootUtils.1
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
            public boolean intercept(LuckyRouteRequest luckyRouteRequest) {
                ILuckyDogWindowConfig iLuckyDogWindowConfigLIZJ;
                String url = luckyRouteRequest.getUrl();
                if (TextUtils.isEmpty(url)) {
                    return false;
                }
                Uri uri = Uri.parse(url);
                if (!"polaris".equals(uri.getHost()) || !ProfileManager.VERSION.equals(uri.getQueryParameter("need_check_version")) || (iLuckyDogWindowConfigLIZJ = AnonymousClass1515.LIZJ()) == null) {
                    return false;
                }
                return iLuckyDogWindowConfigLIZJ.showLowUpdateDialog();
            }
        });
        LuckyRoute.registerInterceptor(TinyPopUpInterceptor.INSTANCE);
    }
}
