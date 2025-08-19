package com.ss.android.ugc.aweme.socialnotice.cache;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class NoticeCacheRefreshController {
    public volatile Runnable LIZ;
    public volatile boolean LIZIZ;

    public final void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = runnable;
        if (this.LIZIZ) {
            if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                runnable.run();
            } else {
                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS871S0100000_40(runnable, 253));
            }
        }
    }
}
