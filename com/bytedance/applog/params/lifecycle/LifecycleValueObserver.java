package com.bytedance.applog.params.lifecycle;

import X.C21668519kO;
import Y.ARunnableS381S0100000_45;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS876S0100000_45;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class LifecycleValueObserver implements LifecycleEventObserver {
    public final void destroy() {
        ALambdaS876S0100000_45 aLambdaS876S0100000_45 = new ALambdaS876S0100000_45(this, 1);
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "UtilsKt_mainThreadRun");
            transmitHandler.post(new ARunnableS381S0100000_45(aLambdaS876S0100000_45, 0));
            return;
        }
        aLambdaS876S0100000_45.invoke();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_DESTROY) {
            return;
        }
        C21668519kO.LJIJJ().LJIIIZ(null, "params with lifecycle owner destroyed and onDestroy callback invoke start...", new Object[0]);
        throw null;
    }
}
