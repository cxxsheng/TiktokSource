package com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler;

import X.C1554280qRL;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public class DefaultWebUrlHandler extends AbsAdRouterHandler {
    public final Lazy LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(297));

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJJIJL;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        String webUrl;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ.LIZ.LIZ);
        if (awemeRawAdLIZIZ != null) {
            webUrl = awemeRawAdLIZIZ.getWebUrl();
        } else {
            webUrl = null;
        }
        if (webUrl == null || webUrl.length() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        return ((IAdContainerService) this.LJJLIIIJJI.getValue()).LJIILIIL(new C1554280qRL(LJFF(), null, null, false, null, false, null, this.LIZIZ.LIZ.LIZ, 1918));
    }
}
