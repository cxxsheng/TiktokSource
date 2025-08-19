package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.repository;

import X.C0ME3;
import X.C862103Ii;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.repository.StateHelperKt;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class StateHelperKt {
    public static final void LIZ(final C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow, final C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(c2FeedAbsFlow, "<this>");
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        if (!Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "StateHelperKt_observeC2FlowStatus");
            transmitHandler.post(new Runnable() { // from class: X.0MEJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StateHelperKt.LIZ(c2FeedAbsFlow, archContext);
                }
            });
            return;
        }
        BaseDataFlowViewModel.this.c.observe(archContext.getFragment(), new C862103Ii(new ALambdaS897S0100000_13(archContext, 92)));
        BaseDataFlowViewModel.this.j.observe(archContext.getFragment(), new C862103Ii(new ALambdaS897S0100000_13(archContext, 93)));
        BaseDataFlowViewModel.this.i.observe(archContext.getFragment(), new C862103Ii(new ALambdaS897S0100000_13(archContext, 94)));
        BaseDataFlowViewModel.this.n.observe(archContext.getFragment(), new C862103Ii(new ALambdaS897S0100000_13(archContext, 95)));
        BaseDataFlowViewModel.this.f10125m.observe(archContext.getFragment(), new C862103Ii(new ALambdaS897S0100000_13(archContext, 96)));
        BaseDataFlowViewModel.this.e.observe(archContext.getFragment(), new C862103Ii(new ALambdaS897S0100000_13(archContext, 97)));
        BaseDataFlowViewModel.this.h.observe(archContext.getFragment(), new C862103Ii(new ALambdaS897S0100000_13(archContext, 98)));
    }
}
