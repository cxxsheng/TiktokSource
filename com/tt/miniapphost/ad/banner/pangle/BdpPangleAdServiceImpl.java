package com.tt.miniapphost.ad.banner.pangle;

import android.app.Application;
import com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BdpPangleAdServiceImpl implements BdpPangleAdService {
    @Override // com.tt.miniapphost.ad.banner.pangle.BdpPangleAdService
    public void initPangleAd(Application application, BdpPangleAdService.PangleInitCallback callback) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFailed(-1, "host not support");
    }
}
