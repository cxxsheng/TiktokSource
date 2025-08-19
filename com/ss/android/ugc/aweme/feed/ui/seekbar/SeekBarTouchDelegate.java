package com.ss.android.ugc.aweme.feed.ui.seekbar;

import X.InterfaceC1681710tks;
import X.InterfaceC1681720tkt;
import X.InterfaceC285540B0z;
import X.RunnableC1681700tkr;
import android.app.Activity;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarTouchDelegate;
import com.ss.android.ugc.aweme.feed.utils.ScrollDetector;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeekBarTouchDelegate implements InterfaceC285540B0z {
    public final InterfaceC1681710tks LIZ;
    public boolean LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final Lazy LJI;
    public final RunnableC1681700tkr LJII;
    public final Lazy LJIIIIZZ;

    public final ScrollDetector LIZIZ() {
        return (ScrollDetector) this.LJIIIIZZ.getValue();
    }

    public final void LIZ() {
        if (this.LJFF) {
            QmiHandler.removeCallbacks2((Handler) this.LJI.getValue(), this.LJII);
            this.LJFF = false;
        }
        if (this.LJ) {
            this.LJ = false;
            InterfaceC1681720tkt interfaceC1681720tktLIZLLL = this.LIZ.LIZLLL();
            if (interfaceC1681720tktLIZLLL != null) {
                interfaceC1681720tktLIZLLL.LJ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tkr] */
    public SeekBarTouchDelegate(InterfaceC1681710tks manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        this.LJI = LazyKt__LazyJVMKt.lazy((SeekBarTouchDelegate$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarTouchDelegate$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SeekBarTouchDelegate$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJII = new Runnable() { // from class: X.0tkr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SeekBarTouchDelegate seekBarTouchDelegate = this.a;
                if (seekBarTouchDelegate.LIZ.LIZJ((int) seekBarTouchDelegate.LIZJ, (int) seekBarTouchDelegate.LIZLLL) && this.a.LIZ.enableLongPress()) {
                    SeekBarTouchDelegate seekBarTouchDelegate2 = this.a;
                    seekBarTouchDelegate2.LJ = true;
                    InterfaceC1681720tkt interfaceC1681720tktLIZLLL = seekBarTouchDelegate2.LIZ.LIZLLL();
                    if (interfaceC1681720tktLIZLLL != null) {
                        interfaceC1681720tktLIZLLL.LJIIIIZZ();
                    }
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity != null) {
                        currentActivity.dispatchTouchEvent(MotionEvent.obtain(SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime(), 2, this.a.LIZIZ().LJ, this.a.LIZIZ().LJFF, 0));
                    }
                    this.a.LIZIZ = true;
                }
            }
        };
        this.LJIIIIZZ = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 447));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    @Override // X.InterfaceC285540B0z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarTouchDelegate.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
