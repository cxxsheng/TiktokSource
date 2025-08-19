package com.ss.android.ugc.aweme.ad.runtime.depend;

import X.C1534780pvt;
import X.C1545400qD1;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.commercialize.service.RifleAdPreloadServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BDASdkAdWebViewDepend extends C1545400qD1 {
    @Override // X.C1545400qD1, com.bytedance.android.ad.sdk.api.webview.IAdWebViewDepend
    public final String LIZ() {
        return C1534780pvt.LIZ();
    }

    @Override // X.C1545400qD1, com.bytedance.android.ad.sdk.api.webview.IAdWebViewDepend
    public final View createLoadingView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View containerLoadingView = RifleAdPreloadServiceImpl.LJ().getContainerLoadingView(context);
        if (containerLoadingView == null) {
            return BulletService.createIBulletServicebyMonsterPlugin(false).getBulletLoadingView(context);
        }
        return containerLoadingView;
    }
}
