package com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler;

import X.C1550160qKh;
import X.InterfaceC1554110qR4;
import android.app.Activity;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public class LynxOpenHandler extends AbsAdRouterHandler {
    public final Lazy LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(298));

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return "lynx_landpage";
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        if (AdRouteOutCertExp.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("41027586", new HashMap(), (Activity) null, (Map<String, ? extends Object>) null);
        }
        return ((IAdContainerService) this.LJJLIIIJJI.getValue()).LJIILJJIL(this.LIZIZ, LJFF());
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLandPageService.Companion.getClass();
        InterfaceC1554110qR4 adLynxLandPageUtils = C1550160qKh.LIZ().getAdLynxLandPageUtils();
        Aweme aweme = this.LIZIZ.LIZ.LIZ;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (adLynxLandPageUtils.LIZIZ(awemeRawAdLIZIZ) && !this.LIZIZ.LJIIIIZZ.LIZ) {
            return true;
        }
        return false;
    }
}
