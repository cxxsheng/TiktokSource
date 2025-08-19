package com.tt.miniapphost.ad.splash;

import X.C18YM;
import android.content.Context;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapphost.ad.splash.BdpSplashAdService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpSplashAdServiceImpl implements BdpSplashAdService {
    @Override // com.tt.miniapphost.ad.splash.BdpSplashAdService
    public void splashAdJump(Context context, C18YM info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.tt.miniapphost.ad.splash.BdpSplashAdService
    public void initSplashAd(BdpAppContext context, HashMap<String, Object> map, BdpSplashAdService.SplashAdInitCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFailed(-1, "host not support");
    }
}
