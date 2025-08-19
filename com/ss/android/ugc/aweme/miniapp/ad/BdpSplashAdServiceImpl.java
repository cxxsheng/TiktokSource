package com.ss.android.ugc.aweme.miniapp.ad;

import X.C1569190qpO;
import X.C18YM;
import X.C18Z9;
import X.InterfaceC1095160eUp;
import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.ad.splash.BdpSplashAdService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BdpSplashAdServiceImpl implements BdpSplashAdService {
    static {
        new Companion(0);
    }

    /* loaded from: classes35.dex */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.tt.miniapphost.ad.splash.BdpSplashAdService
    public final void splashAdJump(Context context, C18YM info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
        SplashService.LJJI().LJIL();
        C1569190qpO.LIZ(context, info.LJIIIZ, info.LIZ, info.LJ, true, info, info.LJIIZILJ);
    }

    @Override // com.tt.miniapphost.ad.splash.BdpSplashAdService
    public final void initSplashAd(BdpAppContext context, final HashMap<String, Object> map, BdpSplashAdService.SplashAdInitCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.i("BdpSplashAdServiceImpl", "start initSplashAd");
        MiniAppBDASdkRuntimeInitHelper.INSTANCE.ensureInit();
        Application context2 = context.getApplicationContext();
        Intrinsics.checkNotNullParameter(context2, "context");
        C18Z9 c18z9 = new C18Z9(context2);
        c18z9.LIZIZ = new InterfaceC1095160eUp() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpSplashAdServiceImpl.initSplashAd.1
            @Override // X.InterfaceC1095160eUp
            public final HashMap<String, Object> LIZ() {
                HashMap<String, Object> map2 = map;
                if (map2 == null) {
                    return new HashMap<>();
                }
                return map2;
            }

            @Override // X.InterfaceC1095160eUp
            public final String LIZIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
                sb.append("/api/ad/splash/micro/v14/");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("request url=");
                sb2.append(strRelease);
                BdpLogger.d("BdpSplashAdServiceImpl", StringBuilderCache.release(sb2));
                return strRelease;
            }
        };
        callback.onSuccess(c18z9);
    }
}
