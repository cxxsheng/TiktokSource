package com.bytedance.android.xr.fusion;

import X.InterfaceC1811550x8I;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AvCallViewDelegate$tryShowScreenLongVideoTabGuide$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AvCallViewDelegate a;

    public AvCallViewDelegate$tryShowScreenLongVideoTabGuide$1(AvCallViewDelegate avCallViewDelegate) {
        this.a = avCallViewDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Intrinsics.areEqual(XQContextImpl.LJIIIIZZ().getCurrentActivity(), this.a.a)) {
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJJI()) {
                InterfaceC1811550x8I interfaceC1811550x8ILJJJ = this.a.LJJJ();
                if (interfaceC1811550x8ILJJJ != null) {
                    interfaceC1811550x8ILJJJ.LJIIIIZZ(new ALambdaS867S0100000_36(this.a, 104));
                    return;
                }
                return;
            }
        }
        AvCallViewDelegate avCallViewDelegate = this.a;
        avCallViewDelegate.LJJJJIZL().postDelayed(new AvCallViewDelegate$tryShowScreenLongVideoTabGuide$1(avCallViewDelegate), 1000L);
    }
}
