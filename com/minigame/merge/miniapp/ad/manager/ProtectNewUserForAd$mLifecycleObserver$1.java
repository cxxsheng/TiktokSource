package com.minigame.merge.miniapp.ad.manager;

import X.RunnableC1805390wyM;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS68S0200100_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ProtectNewUserForAd$mLifecycleObserver$1 extends ILifecycleObserver {
    public final String a;
    public long b;
    public boolean c;
    public final RunnableC1805390wyM d;
    public final /* synthetic */ ProtectNewUserForAd e;

    public ProtectNewUserForAd$mLifecycleObserver$1(ProtectNewUserForAd protectNewUserForAd) {
        this.e = protectNewUserForAd;
        String appId = protectNewUserForAd.LIZ.getAppInfo().getAppId();
        this.a = appId == null ? "" : appId;
        this.d = new RunnableC1805390wyM(protectNewUserForAd, this);
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
    public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            String str = this.e.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lifecycle onShow appId:");
            sb.append(this.a);
            BdpLogger.d(str, StringBuilderCache.release(sb));
            this.b = System.nanoTime();
            this.c = true;
            BdpPool.runOnAsyncIfMain(new ALambdaS560S0200000_35(this.e, this, 37));
            return;
        }
        if (event != Lifecycle.Event.ON_STOP) {
            return;
        }
        String str2 = this.e.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lifecycle onHide appId:");
        sb2.append(this.a);
        BdpLogger.d(str2, StringBuilderCache.release(sb2));
        this.c = false;
        BdpPool.cancelRunnable(this.d);
        long jNanoTime = (System.nanoTime() - this.b) / 1000000000;
        if (jNanoTime <= 0) {
            return;
        }
        BdpPool.runOnAsyncIfMain(new ALambdaS68S0200100_35(this.e, this, jNanoTime, 0));
    }
}
