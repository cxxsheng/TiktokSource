package com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework;

import X.C1FIY;
import Y.ATListenerS654S0100000_50;
import android.animation.ValueAnimator;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressEventDelegate;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LongPressEventDelegate {
    public final View LIZ;
    public boolean LIZIZ;
    public final long LIZJ;
    public View.OnLongClickListener LIZLLL;
    public Function2<? super View, ? super Float, Unit> LJ;
    public boolean LJFF;
    public final C1FIY LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;

    public LongPressEventDelegate(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = true;
        this.LIZJ = ViewConfiguration.getLongPressTimeout();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1FIY
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 9527) {
                        LongPressEventDelegate longPressEventDelegate = this.r;
                        longPressEventDelegate.LJFF = false;
                        View.OnLongClickListener onLongClickListener = longPressEventDelegate.LIZLLL;
                        if (onLongClickListener != null) {
                            onLongClickListener.onLongClick(longPressEventDelegate.LIZ);
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LongPressEventDelegate_<init>_handle");
        this.LJI = (C1FIY) transmitHandler;
        this.LJII = FeedDescExternalKt.LIZLLL(new ALambdaS881S0100000_50(this, 205));
        this.LJIIIIZZ = FeedDescExternalKt.LIZLLL(new ALambdaS881S0100000_50(this, 206));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS654S0100000_50(this, 1));
    }

    public final void LIZ(boolean z) {
        if (!this.LIZIZ) {
            return;
        }
        if (z) {
            if (((ValueAnimator) this.LJIIIIZZ.getValue()).isRunning()) {
                ((ValueAnimator) this.LJIIIIZZ.getValue()).cancel();
            }
            ((ValueAnimator) this.LJII.getValue()).start();
        } else {
            if (((ValueAnimator) this.LJII.getValue()).isRunning()) {
                ((ValueAnimator) this.LJII.getValue()).cancel();
            }
            ((ValueAnimator) this.LJIIIIZZ.getValue()).start();
        }
    }
}
