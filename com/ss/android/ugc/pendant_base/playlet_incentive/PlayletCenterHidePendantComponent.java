package com.ss.android.ugc.pendant_base.playlet_incentive;

import X.C1134430fWA;
import X.C1690660tzJ;
import X.C779860Ubl;
import X.InterfaceC1659530tB6;
import Y.AObserverS255S0100000_25;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PlayletCenterHidePendantComponent extends AbsFeedComponent {
    public AObserverS255S0100000_25 j;
    public final String k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PlayletCenterHidePendantComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCenterHidePendantComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = "PlayletCenterHidePendantComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C779860Ubl.LIZJ(this.k, "onViewCreated");
        if (this.j == null) {
            final AObserverS255S0100000_25 aObserverS255S0100000_25 = new AObserverS255S0100000_25(this, 11);
            this.j = aObserverS255S0100000_25;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                C1134430fWA.LIZ.getClass();
                C1134430fWA.LJIJ.observeForever(aObserverS255S0100000_25);
            } else {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlayletCenterHidePendantComponent_observerQuitPlaylet");
                transmitHandler.post(new Runnable() { // from class: X.0fKO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1134430fWA.LIZ.getClass();
                        C1134430fWA.LJIJ.observeForever(aObserverS255S0100000_25);
                    }
                });
            }
        }
    }
}
