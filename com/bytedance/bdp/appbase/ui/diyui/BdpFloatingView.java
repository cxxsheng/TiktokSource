package com.bytedance.bdp.appbase.ui.diyui;

import X.C0JW0;
import X.HandlerC497420JVx;
import X.RunnableC497430JVy;
import X.RunnableC497440JVz;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class BdpFloatingView {
    public boolean LIZ;
    public final WeakReference<Activity> LIZIZ;
    public final IFloatingView LIZJ;
    public ViewGroup LIZLLL;
    public final AnimatorSet LJ;
    public final boolean LJFF;
    public final ViewGroup.LayoutParams LJI;
    public C0JW0 LJII;
    public final HandlerC497420JVx LJIIIIZZ;
    public final RunnableC497430JVy LJIIIZ;
    public final RunnableC497440JVz LJIIJ;

    public interface IFloatingView {
        String getType();

        View getView();
    }

    public ViewGroup getContainerView() {
        return this.LIZLLL;
    }

    public final String LIZ() {
        if (this.LIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL.hashCode());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(this.LIZJ.getType().hashCode());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(this.LIZJ.getType().hashCode());
        return StringBuilderCache.release(sb2);
    }

    public void setContainerView(ViewGroup viewGroup) {
        this.LIZLLL = viewGroup;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0JVy] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0JVz] */
    public BdpFloatingView(Activity activity, IFloatingView iFloatingView, ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, AnimatorSet animatorSet, boolean z) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0JVx
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r6) {
                /*
                    r5 = this;
                    int r0 = r6.what
                    if (r0 != 0) goto L23
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r0 = r5.r
                    r0.getClass()
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r0 = r5.r
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView$IFloatingView r0 = r0.LIZJ
                    android.view.View r0 = r0.getView()
                    com.bytedance.bdp.bdpbase.util.UIUtils.removeParentView(r0)
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r1 = r5.r
                    X.0JW0 r0 = r1.LJII
                    if (r0 == 0) goto L1d
                    r0.LIZ(r1)
                L1d:
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r1 = r5.r
                    r0 = 0
                    r1.LIZ = r0
                L22:
                    return
                L23:
                    r2 = 1
                    if (r0 != r2) goto L22
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r0 = r5.r
                    r0.getClass()
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r0 = r5.r
                    java.lang.ref.WeakReference<android.app.Activity> r0 = r0.LIZIZ
                    java.lang.Object r4 = r0.get()
                    android.app.Activity r4 = (android.app.Activity) r4
                    if (r4 != 0) goto L38
                    return
                L38:
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r0 = r5.r
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView$IFloatingView r0 = r0.LIZJ
                    android.view.View r3 = r0.getView()
                    if (r3 != 0) goto L43
                    return
                L43:
                    com.bytedance.bdp.bdpbase.util.UIUtils.removeParentView(r3)
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r0 = r5.r
                    android.view.ViewGroup r1 = r0.LIZLLL
                    if (r1 != 0) goto L7d
                    android.view.Window r0 = r4.getWindow()
                    if (r0 == 0) goto L6d
                    android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
                    boolean r0 = r1 instanceof android.view.ViewGroup
                    if (r0 == 0) goto L6d
                    android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                L5c:
                    if (r1 == 0) goto L77
                    android.view.ViewParent r0 = r1.getParent()
                    boolean r0 = r0 instanceof android.view.ViewGroup
                    if (r0 == 0) goto L77
                    android.view.ViewParent r1 = r1.getParent()
                    android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                    goto L5c
                L6d:
                    r0 = 16908290(0x1020002, float:2.3877235E-38)
                    android.view.View r1 = r4.findViewById(r0)
                    android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                    goto L5c
                L77:
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r0 = r5.r
                    r0.LIZLLL = r1
                    if (r1 == 0) goto L22
                L7d:
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r0 = r5.r
                    android.view.ViewGroup$LayoutParams r0 = r0.LJI
                    r1.addView(r3, r0)
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r1 = r5.r
                    X.0JW0 r0 = r1.LJII
                    if (r0 == 0) goto L8d
                    r0.LIZIZ(r1)
                L8d:
                    com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView r1 = r5.r
                    boolean r0 = r1.LIZ
                    if (r0 != 0) goto L22
                    r1.LIZ = r2
                    X.0JVx r3 = r1.LJIIIIZZ
                    X.0JVy r2 = r1.LJIIIZ
                    r0 = 0
                    r3.postDelayed(r2, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC497420JVx.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "BdpFloatingView_<init>_mHandler");
        this.LJIIIIZZ = (HandlerC497420JVx) transmitHandler;
        this.LJIIIZ = new Runnable() { // from class: X.0JVy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpFloatingView bdpFloatingView = this.a;
                if (bdpFloatingView.LIZ) {
                    AnimatorSet animatorSet2 = bdpFloatingView.LJ;
                    long duration = 0;
                    if (animatorSet2 != null) {
                        animatorSet2.start();
                        if (Build.VERSION.SDK_INT >= 24) {
                            duration = this.a.LJ.getTotalDuration();
                        } else {
                            Iterator<Animator> it = this.a.LJ.getChildAnimations().iterator();
                            while (it.hasNext()) {
                                duration += it.next().getDuration();
                            }
                        }
                    }
                    BdpFloatingView bdpFloatingView2 = this.a;
                    if (bdpFloatingView2.LJFF && duration != -1) {
                        bdpFloatingView2.LJIIIIZZ.postDelayed(bdpFloatingView2.LJIIJ, duration);
                    }
                }
            }
        };
        this.LJIIJ = new Runnable() { // from class: X.0JVz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                sendEmptyMessage(0);
            }
        };
        this.LIZIZ = new WeakReference<>(activity);
        this.LIZJ = iFloatingView;
        this.LIZLLL = viewGroup;
        this.LJI = layoutParams;
        this.LJ = animatorSet;
        this.LJFF = z;
    }
}
