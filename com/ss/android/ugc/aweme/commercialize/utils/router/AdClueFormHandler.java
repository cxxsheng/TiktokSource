package com.ss.android.ugc.aweme.commercialize.utils.router;

import X.C1020003s3;
import X.C1550160qKh;
import X.C1558850qYi;
import X.InterfaceC1554110qR4;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class AdClueFormHandler extends AbsAdRouterHandler {
    public final Lazy LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(300));

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJJJJLL;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        AwemeAdData awemeAdData;
        String webUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData2;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ2 == null || (awemeAdData = awemeRawAdLIZIZ2.adData) == null || (webUrl = awemeAdData.getWebUrl()) == null || C1020003s3.LIZIZ(webUrl) || ((LJ() != 2 && LJ() != 38 && LJ() != 45) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL())) != null && (awemeAdData2 = awemeRawAdLIZIZ.adData) != null && awemeAdData2.getEnableClueExtraUrl() == 0))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        AwemeAdData awemeAdData;
        int enableClueExtraUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeAdData awemeAdData2;
        String webUrl;
        NativeSiteConfig nativeSiteConfig;
        String lynxScheme;
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ3 == null || (awemeAdData = awemeRawAdLIZIZ3.adData) == null || (enableClueExtraUrl = awemeAdData.getEnableClueExtraUrl()) == 0) {
            return false;
        }
        IAdLandPageService.Companion.getClass();
        InterfaceC1554110qR4 adLynxLandPageUtils = C1550160qKh.LIZ().getAdLynxLandPageUtils();
        Aweme aweme = this.LIZIZ.LIZ.LIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (adLynxLandPageUtils.LIZIZ(awemeRawAdLIZIZ) && !this.LIZIZ.LJIIIIZZ.LIZ) {
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
            if (awemeRawAdLIZIZ4 != null && (nativeSiteConfig = awemeRawAdLIZIZ4.getNativeSiteConfig()) != null && (lynxScheme = nativeSiteConfig.getLynxScheme()) != null) {
                return AdRouterHandlerDepend.INSTANCE.open(LJFF(), lynxScheme);
            }
        } else {
            if (enableClueExtraUrl == 2) {
                Context contextLJFF = LJFF();
                if (!(contextLJFF instanceof FragmentActivity)) {
                    return false;
                }
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
                iAdContainerServiceLIZ.LJIILL(c1558850qYi.LIZ, c1558850qYi.LJIIJ, c1558850qYi.LJIIIZ).show(((FragmentActivity) contextLJFF).getSupportFragmentManager(), "xscreen_landpage");
                return true;
            }
            if (enableClueExtraUrl == 1 && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LIZLLL())) != null && (awemeAdData2 = awemeRawAdLIZIZ2.adData) != null && (webUrl = awemeAdData2.getWebUrl()) != null) {
                return ((IAdContainerService) this.LJJLIIIJJI.getValue()).LJI(LJFF(), webUrl, this.LIZIZ);
            }
        }
        return false;
    }
}
