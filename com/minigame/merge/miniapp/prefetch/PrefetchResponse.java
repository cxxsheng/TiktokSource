package com.minigame.merge.miniapp.prefetch;

import com.bytedance.bdp.appbase.network.download.BdpDownloadResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PrefetchResponse {
    public final BdpDownloadResponse LIZ;
    public PrefetchResponse LIZIZ;
    public final Lazy LIZJ;

    public final void LIZ() {
        if (this.LIZ.getCode() == -100) {
            synchronized (this.LIZJ.getValue()) {
                try {
                    this.LIZJ.getValue().notifyAll();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.mi.me.m.pre3.pre70", "unl1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public PrefetchResponse(BdpDownloadResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(353));
        this.LIZ = response;
    }
}
