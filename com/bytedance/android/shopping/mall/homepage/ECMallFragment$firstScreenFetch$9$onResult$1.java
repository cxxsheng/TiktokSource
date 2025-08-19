package com.bytedance.android.shopping.mall.homepage;

import X.C583280MnT;
import X.C589400MxL;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS190S1100000_14;

/* loaded from: classes7.dex */
public final class ECMallFragment$firstScreenFetch$9$onResult$1 implements Runnable {
    public CallbackRunnable _d_p;
    public volatile boolean a;
    public final /* synthetic */ ECMallFragment b;
    public final /* synthetic */ C583280MnT c;
    public final /* synthetic */ String d;

    @Override // java.lang.Runnable
    public final void run() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C589400MxL c589400MxL = C589400MxL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupRenderOpt, renderPopupRunnable#run(), timestamp = ");
        sb.append(System.currentTimeMillis());
        ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
        if (this.b.NV() != null) {
            final ECMallFragment eCMallFragment = this.b;
            TransmitHandler transmitHandler = eCMallFragment.u2;
            final C583280MnT c583280MnT = this.c;
            final String str = this.d;
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new Runnable() { // from class: X.0MnU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.a) {
                        return;
                    }
                    Lazy lazy2 = ECMallLogUtil.LIZ;
                    C589400MxL c589400MxL2 = C589400MxL.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PopupRenderOpt, render popup start with post, timestamp = ");
                    sb2.append(System.currentTimeMillis());
                    ECMallLogUtil.LIZLLL(c589400MxL2, StringBuilderCache.release(sb2));
                    this.a.a = true;
                    eCMallFragment.f7162O = null;
                    c583280MnT.LIZIZ = false;
                    eCMallFragment.d.LJIIIZ(str);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PopupRenderOpt, render popup end with post, timestamp = ");
                    sb3.append(System.currentTimeMillis());
                    ECMallLogUtil.LIZLLL(c589400MxL2, StringBuilderCache.release(sb3));
                }
            });
            return;
        }
        if (this.a) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PopupRenderOpt, render popup start with callback, timestamp = ");
        sb2.append(System.currentTimeMillis());
        ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb2));
        this.a = true;
        this.b.f7162O = null;
        this.c.LIZIZ = false;
        ECMallFragment eCMallFragment2 = this.b;
        eCMallFragment2.f7163X = new ALambdaS190S1100000_14(eCMallFragment2, this.d, 15);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PopupRenderOpt, render popup end with callback, timestamp = ");
        sb3.append(System.currentTimeMillis());
        ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb3));
    }

    public ECMallFragment$firstScreenFetch$9$onResult$1(ECMallFragment eCMallFragment, C583280MnT c583280MnT, String str) {
        this.b = eCMallFragment;
        this.c = c583280MnT;
        this.d = str;
    }
}
