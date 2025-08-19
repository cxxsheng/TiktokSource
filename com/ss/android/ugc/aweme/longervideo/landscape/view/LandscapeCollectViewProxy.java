package com.ss.android.ugc.aweme.longervideo.landscape.view;

import X.C2266508nc;
import X.InterfaceC1340780ksz;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LandscapeCollectViewProxy implements InterfaceC1340780ksz {
    public final C2266508nc LIZ;
    public final TransmitHandler LIZIZ;

    @Override // X.InterfaceC1340780ksz
    public final void onBind() {
    }

    @Override // X.InterfaceC1340780ksz
    public final void onUnBind() {
    }

    @Override // X.InterfaceC1340780ksz
    public final Context context() {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.InterfaceC1340780ksz
    public final void performClick() {
        this.LIZIZ.post(new Runnable() { // from class: X.1FAA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.getImgView().performClick();
            }
        });
    }

    @Override // X.InterfaceC1340780ksz
    public final void setAccessibilityMsg(final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZIZ.post(new Runnable() { // from class: X.1FA8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.setContentDescription(msg);
            }
        });
    }

    @Override // X.InterfaceC1340780ksz
    public final void setText(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZIZ.post(new Runnable() { // from class: X.1FAC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.setText(text);
            }
        });
    }

    @Override // X.InterfaceC1340780ksz
    public final void setToCollect(final boolean z) {
        this.LIZIZ.post(new Runnable() { // from class: X.1FA9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"), z);
            }
        });
    }

    @Override // X.InterfaceC1340780ksz
    public final void setToUnCollect(final boolean z) {
        this.LIZIZ.post(new Runnable() { // from class: X.1FAB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.LIZIZ(-1, z);
            }
        });
    }

    public LandscapeCollectViewProxy(C2266508nc view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LandscapeCollectViewProxy_<init>_uiHandler");
        this.LIZIZ = transmitHandler;
    }

    @Override // X.InterfaceC1340780ksz
    public final void setClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.setOnClick(new ALambdaS881S0100000_50(listener, (Function0<Unit>) 227));
    }
}
