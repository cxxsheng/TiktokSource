package com.ss.android.ugc.aweme.c2page.impl.component.newarch;

import X.C0XIN;
import X.C1240930iHw;
import X.C1AIE;
import X.C1B8J;
import X.InterfaceC1231840i3H;
import androidx.core.view.KeyEventDispatcher;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.c2page.exp.C2ExitBackOptExp;
import com.ss.android.ugc.aweme.c2page.impl.component.newarch.FeedExitOptComponent;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* loaded from: classes42.dex */
public final class FeedExitOptComponent extends C1B8J implements InterfaceC1231840i3H {
    public final TransmitHandler b;
    public final C1AIE c;

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    public FeedExitOptComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedExitOptComponent_<init>_backClickHandler");
        this.b = transmitHandler;
        this.c = C1AIE.a;
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        C0XIN c0xin;
        if (num != null && num.intValue() == 1) {
            C2VariableStore.INSTANCE.getClass();
            if (C2VariableStore.LJIIIZ("homepage_square").LJIL) {
                C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("拦截 back 一段时间: ");
                Lazy lazy = C2ExitBackOptExp.LIZIZ;
                sb.append(((Number) lazy.getValue()).intValue() * 1);
                c1240930iHw.i("FeedExitOptComponent", StringBuilderCache.release(sb));
                KeyEventDispatcher.Component activity = LJIILIIL().getFragment().getActivity();
                if ((activity instanceof C0XIN) && (c0xin = (C0XIN) activity) != null) {
                    c0xin.registerActivityOnKeyDownListener(this.c);
                }
                this.b.postDelayed(new Runnable() { // from class: X.1AHm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0XIN c0xin2;
                        FeedExitOptComponent feedExitOptComponent = this.a;
                        KeyEventDispatcher.Component activity2 = feedExitOptComponent.LJIILIIL().getFragment().getActivity();
                        if ((activity2 instanceof C0XIN) && (c0xin2 = (C0XIN) activity2) != null) {
                            c0xin2.unRegisterActivityOnKeyDownListener(feedExitOptComponent.c);
                        }
                    }
                }, ((Number) lazy.getValue()).intValue() * 1);
            }
        }
        C2VariableStore.INSTANCE.getClass();
        C2VariableStore.LJIIIZ("homepage_square").LJIL = false;
    }
}
