package com.ss.android.ugc.aweme.im.sdk.share.utils;

import X.C1EVE;
import Y.ATListenerS653S0100000_49;
import android.animation.ValueAnimator;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.share.utils.LongPressEventDelegate;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LongPressEventDelegate {
    public final View LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public View.OnLongClickListener LIZLLL;
    public Function2<? super View, ? super Float, Unit> LJ;
    public boolean LJFF;
    public float LJI;
    public float LJII;
    public final Lazy LJIIIIZZ;
    public final C1EVE LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public Function2<? super View, ? super MotionEvent, Unit> LJIIL;

    public LongPressEventDelegate(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = true;
        this.LIZJ = ViewConfiguration.getLongPressTimeout();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 162));
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1EVE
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
        this.LJIIIZ = (C1EVE) transmitHandler;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 161));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 163));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS653S0100000_49(this, 13));
    }

    public final void LIZ(boolean z) {
        if (!this.LIZIZ) {
            return;
        }
        if (z) {
            if (((ValueAnimator) this.LJIIJJI.getValue()).isRunning()) {
                ((ValueAnimator) this.LJIIJJI.getValue()).cancel();
            }
            ((ValueAnimator) this.LJIIJ.getValue()).start();
        } else {
            if (((ValueAnimator) this.LJIIJ.getValue()).isRunning()) {
                ((ValueAnimator) this.LJIIJ.getValue()).cancel();
            }
            ((ValueAnimator) this.LJIIJJI.getValue()).start();
        }
    }
}
