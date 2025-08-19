package com.bytedance.android.shopping.cart_common;

import android.content.res.Resources;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class PostFrameTask implements Choreographer.FrameCallback {
    public final Function0<Unit> a;
    public int b;
    public final TransmitHandler c;

    public PostFrameTask(Function0 function0) {
        this.a = function0;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PostFrameTask_<init>_mainHandler");
        this.c = transmitHandler;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) throws JSONException, NoSuchFieldException, NoSuchMethodException, Resources.NotFoundException, SecurityException {
        int i = this.b + 1;
        this.b = i;
        if (i == 2) {
            Function0<Unit> function0 = this.a;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        final ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 520);
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            aLambdaS838S0100000_7.invoke();
        } else {
            this.c.post(new Runnable(aLambdaS838S0100000_7) { // from class: X.0DzS
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS838S0100000_7, "function");
                    this.a = aLambdaS838S0100000_7;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }
}
