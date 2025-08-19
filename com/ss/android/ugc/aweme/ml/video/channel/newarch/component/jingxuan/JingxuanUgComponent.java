package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.jingxuan;

import X.C1B8J;
import android.os.Bundle;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshComponent;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class JingxuanUgComponent extends C1B8J {
    @Override // X.C1B8J
    public final void LJIJ() {
        HomePageRouteServiceImpl.LJIIIIZZ().LJFF(LJIILIIL().getFragment(), new IRouteListener() { // from class: X.1B5z
            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
                AutoRefreshComponent autoRefreshComponent;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(type, "type");
                if (Intrinsics.areEqual(tabId, "homepage_mediumvideo") && !IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing() && (autoRefreshComponent = (AutoRefreshComponent) this.a.LJIILIIL().aU0(Reflection.getOrCreateKotlinClass(AutoRefreshComponent.class))) != null) {
                    autoRefreshComponent.LJJIIJZLJL(null);
                }
            }

            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            public final void Lx(Bundle bundle, String str, String str2) {
                C1013620cNJ.LIZ(str, str2, bundle);
            }
        });
    }
}
