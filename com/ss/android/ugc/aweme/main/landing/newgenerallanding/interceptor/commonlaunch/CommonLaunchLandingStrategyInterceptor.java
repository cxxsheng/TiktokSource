package com.ss.android.ugc.aweme.main.landing.newgenerallanding.interceptor.commonlaunch;

import X.C1BSE;
import X.C1BSJ;
import X.C1DEZ;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.land.interceptor.BaseGeneralLandingStrategyInterceptor;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import com.ss.android.ugc.aweme.main.landing.SplashAdAvoidType;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CommonLaunchLandingStrategyInterceptor implements BaseGeneralLandingStrategyInterceptor {
    public static volatile CommonLaunchLandingStrategyInterceptor LIZIZ;
    public final C1BSJ LIZ = new IRouteListener() { // from class: X.1BSJ
        @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
        public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(type, "type");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSuccess, targetId:");
            sb.append(tabId);
            sb.append(", scene:");
            sb.append(type);
            C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", StringBuilderCache.release(sb));
        }

        @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
        public final void Lx(Bundle bundle, String str, String str2) {
            C1013620cNJ.LIZ(str, str2, bundle);
        }

        @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
        public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(type, "type");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFailed, targetId:");
            sb.append(tabId);
            sb.append(", scene:");
            sb.append(type);
            C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", StringBuilderCache.release(sb));
        }
    };

    public static CommonLaunchLandingStrategyInterceptor LJ() {
        if (LIZIZ == null) {
            synchronized (CommonLaunchLandingStrategyInterceptor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommonLaunchLandingStrategyInterceptor();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.C1BSF
    public final SplashAdAvoidType LIZIZ() {
        return SplashAdAvoidType.ShowSplashAd;
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.interceptor.BaseGeneralLandingStrategyInterceptor
    public final IRouteListener LIZJ() {
        return this.LIZ;
    }

    @Override // X.C1BSI
    public final LandingStrategyType LJII() {
        return LandingStrategyType.CommonLaunchLandingStrategyInterceptor;
    }

    @Override // X.C1BSF
    public final void onClear() {
        C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", "onClear");
    }

    @Override // X.C1BSF
    public final void LIZLLL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.C1BSI
    public final String LIZ(IBootLandingService landingService, C1DEZ c1dez) {
        String strLJFF;
        Intrinsics.checkNotNullParameter(landingService, "landingService");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle, tabId: ");
        if (c1dez != null) {
            strLJFF = c1dez.LJFF();
        } else {
            strLJFF = null;
        }
        sb.append(strLJFF);
        sb.append(", strategy: ");
        sb.append(c1dez);
        C1BSE.LIZ("CommonLaunchLandingStrategyInterceptor", StringBuilderCache.release(sb));
        if (c1dez == null) {
            return null;
        }
        return c1dez.LJFF();
    }
}
