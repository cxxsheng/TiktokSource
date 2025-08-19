package com.ss.android.ugc.aweme.c2feed.ui;

import X.AnonymousClass1463;
import android.widget.FrameLayout;
import androidx.core.view.KeyEventDispatcher;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class C2DetailFeedAnimExtension extends DetailFeedAnimExtension<FeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimExtension
    public boolean customEnteringAnim() {
        final AnonymousClass1463 anonymousClass1463;
        final FrameLayout frameLayoutC0;
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof AnonymousClass1463) {
            anonymousClass1463 = (AnonymousClass1463) activity;
        } else {
            anonymousClass1463 = null;
        }
        if (anonymousClass1463 == null || (frameLayoutC0 = anonymousClass1463.C0()) == null) {
            return false;
        }
        frameLayoutC0.setVisibility(0);
        TimonTransmit.android_view_View_postDelayed(frameLayoutC0, new Runnable() { // from class: X.07lS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (frameLayoutC0.getVisibility() == 0) {
                    frameLayoutC0.setVisibility(8);
                }
            }
        }, 3500L);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "C2DetailFeedAnimExtension_customEnteringAnim");
        transmitHandler.post(new Runnable() { // from class: X.0LiP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.getActivity().isFinishing()) {
                    anonymousClass1463.LLLLIILL(this.a.getDetailFeedContext().LJJIL());
                }
            }
        });
        return true;
    }
}
