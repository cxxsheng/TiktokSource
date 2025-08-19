package com.bytedance.android.shopping.mall.homepage.pagecard.monitor;

import X.C5643021u;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public final class MallDeliveryMonitor$MallDeliveryLifecycleCallback$unregisterRunnable$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MallDeliveryMonitor.MallDeliveryLifecycleCallback a;

    public MallDeliveryMonitor$MallDeliveryLifecycleCallback$unregisterRunnable$1(MallDeliveryMonitor.MallDeliveryLifecycleCallback mallDeliveryLifecycleCallback) {
        this.a = mallDeliveryLifecycleCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5643021u.LIZIZ(new ALambdaS845S0100000_14(this.a, 330));
    }
}
