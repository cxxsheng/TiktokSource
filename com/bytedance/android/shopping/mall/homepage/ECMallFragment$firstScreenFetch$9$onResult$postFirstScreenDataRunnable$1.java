package com.bytedance.android.shopping.mall.homepage;

import X.C0NBR;
import X.C583280MnT;
import X.C589400MxL;
import android.os.Message;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS19S0000100_14;

/* loaded from: classes7.dex */
public final class ECMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ECMallFragment a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ C583280MnT c;

    public ECMallFragment$firstScreenFetch$9$onResult$postFirstScreenDataRunnable$1(ECMallFragment eCMallFragment, ECMallFragment$firstScreenFetch$9$onResult$setFirstScreenDataRunnable$1 eCMallFragment$firstScreenFetch$9$onResult$setFirstScreenDataRunnable$1, C583280MnT c583280MnT) {
        this.a = eCMallFragment;
        this.b = eCMallFragment$firstScreenFetch$9$onResult$setFirstScreenDataRunnable$1;
        this.c = c583280MnT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C583280MnT c583280MnT;
        final String str;
        IHybridHostABService hostAB;
        Object value;
        Integer num = 0;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_first_screen_render_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_first_screen_render_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        if (num.intValue() == 1) {
            Message messageObtain = Message.obtain(this.a.u2, this.b);
            messageObtain.setAsynchronous(true);
            AsyncStackHandler.sendMessageAtFrontOfQueue(this.a.u2, messageObtain);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AsyncStackHandler.postAtFrontOfQueue(this.a.u2, this.b);
        DataEngineWrapper dataEngineWrapper = this.a.b1;
        if (dataEngineWrapper != null) {
            dataEngineWrapper.LJIIZILJ(new ALambdaS19S0000100_14(jCurrentTimeMillis, 3));
        }
        if (this.a.f7162O != null) {
            C589400MxL c589400MxL = C589400MxL.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PopupRenderOpt, invoke in postFirstScreenDataRunnable, timestamp = ");
            sb2.append(System.currentTimeMillis());
            ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb2));
        }
        ECMallFragment$firstScreenFetch$9$onResult$1 eCMallFragment$firstScreenFetch$9$onResult$1 = this.a.f7162O;
        if (eCMallFragment$firstScreenFetch$9$onResult$1 != null) {
            eCMallFragment$firstScreenFetch$9$onResult$1.run();
        }
        if (!this.a.jW() || !this.c.LIZIZ || (str = (c583280MnT = this.c).LIZ) == null) {
            return;
        }
        final ECMallFragment eCMallFragment = this.a;
        if (eCMallFragment.NV() != null) {
            AsyncStackHandler.postAtFrontOfQueue(eCMallFragment.u2, new Runnable() { // from class: X.0MnV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    eCMallFragment.d.LJIIIZ(str);
                }
            });
        } else {
            eCMallFragment.f7163X = new ALambdaS190S1100000_14(eCMallFragment, str, 16);
        }
        c583280MnT.LIZIZ = false;
    }
}
