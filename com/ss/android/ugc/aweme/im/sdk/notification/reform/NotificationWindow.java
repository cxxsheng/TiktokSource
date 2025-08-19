package com.ss.android.ugc.aweme.im.sdk.notification.reform;

import X.AbstractC2246591Cpi;
import X.C1740710vI2;
import X.C2246621Cpl;
import X.InterfaceC2246651Cpo;
import X.InterfaceC2246661Cpp;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class NotificationWindow implements InterfaceC2246651Cpo {
    public ViewGroup LIZ;
    public AbstractC2246591Cpi LIZIZ;
    public DialogInterface.OnDismissListener LIZJ;
    public InterfaceC2246661Cpp LIZLLL;
    public final Lazy LJ;
    public String LJFF;

    @Override // X.InterfaceC2246651Cpo
    public final AbstractC2246591Cpi LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2246651Cpo
    public final String LIZJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2246651Cpo
    public final boolean isShowing() {
        AbstractC2246591Cpi abstractC2246591Cpi = this.LIZIZ;
        if (abstractC2246591Cpi != null) {
            return abstractC2246591Cpi.b;
        }
        return false;
    }

    public NotificationWindow(ViewGroup decorView) {
        Intrinsics.checkNotNullParameter(decorView, "decorView");
        this.LIZ = decorView;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 318));
        this.LJFF = "";
    }

    public static void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationWindow ");
        sb.append(str);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
    }

    public final void LJFF(AbstractC2246591Cpi widget) {
        ViewGroup viewGroupLJIJJLI;
        Intrinsics.checkNotNullParameter(widget, "widget");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNotification ");
        sb.append(widget);
        LIZLLL(StringBuilderCache.release(sb));
        this.LIZIZ = widget;
        QmiHandler.removeMessages2((Handler) this.LJ.getValue(), 1);
        AbstractC2246591Cpi abstractC2246591Cpi = this.LIZIZ;
        if (abstractC2246591Cpi != null && abstractC2246591Cpi.LIZJ() > 0) {
            ((Handler) this.LJ.getValue()).sendEmptyMessageDelayed(1, abstractC2246591Cpi.LIZJ());
        }
        AbstractC2246591Cpi abstractC2246591Cpi2 = this.LIZIZ;
        if (abstractC2246591Cpi2 != null) {
            abstractC2246591Cpi2.g = System.currentTimeMillis();
        }
        widget.getClass();
        widget.d = this;
        widget.LIZIZ().setVisibility(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(PadCustomViewServiceImpl.LIZIZ().LJIIIZ(-1, false), -2);
        layoutParams.gravity = 49;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        layoutParams.topMargin = UIUtils.getStatusBarHeight(appContextManager.getApplicationContext());
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            LIZLLL("showNotification failed, currentActivity is null");
            InterfaceC2246661Cpp interfaceC2246661Cpp = this.LIZLLL;
            if (interfaceC2246661Cpp != null) {
                interfaceC2246661Cpp.LIZ();
            }
            this.LIZLLL = null;
            return;
        }
        if (widget.LJFF()) {
            viewGroupLJIJJLI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLJ.getWindow());
        } else {
            viewGroupLJIJJLI = com.ss.android.ugc.aweme.im.NotificationManager.LIZ().LJIJJLI(activityLJ, this.LIZJ);
        }
        if (viewGroupLJIJJLI == null) {
            LIZLLL("showNotification failed, mDecorView is null");
            InterfaceC2246661Cpp interfaceC2246661Cpp2 = this.LIZLLL;
            if (interfaceC2246661Cpp2 != null) {
                interfaceC2246661Cpp2.LIZ();
            }
            this.LIZLLL = null;
            return;
        }
        this.LIZ = viewGroupLJIJJLI;
        viewGroupLJIJJLI.addView(widget.LIZIZ(), layoutParams);
        ViewCompat.setZ(widget.LIZIZ(), widget.LJI());
        widget.LJIIIIZZ();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(widget.LIZIZ(), "translationY", (-UIUtils.dip2Px(appContextManager.getApplicationContext(), 80.0f)) - UIUtils.getStatusBarHeight(appContextManager.getApplicationContext()), 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        widget.LJIIJ();
        if (!widget.LJII()) {
            C2246621Cpl.LIZ = false;
        }
        InterfaceC2246661Cpp interfaceC2246661Cpp3 = this.LIZLLL;
        if (interfaceC2246661Cpp3 != null) {
            interfaceC2246661Cpp3.onWindowShow();
        }
    }

    public final void LJ(InterfaceC2246661Cpp callback, String id) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(id, "id");
        AbstractC2246591Cpi abstractC2246591Cpi = this.LIZIZ;
        if (abstractC2246591Cpi != null) {
            this.LIZLLL = callback;
            this.LJFF = id;
            LJFF(abstractC2246591Cpi);
            return;
        }
        callback.LIZ();
    }

    @Override // X.InterfaceC2246651Cpo
    public final void LIZ(final Function0 function0, final boolean z) {
        final View viewLIZIZ;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ((Handler) this.LJ.getValue()).post(new Runnable() { // from class: X.1Cpm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ(function0, z);
                }
            });
            return;
        }
        QmiHandler.removeMessages2((Handler) this.LJ.getValue(), 1);
        final ALambdaS573S0200000_48 aLambdaS573S0200000_48 = new ALambdaS573S0200000_48(function0, (Function0<Unit>) this, (NotificationWindow) 51);
        AbstractC2246591Cpi abstractC2246591Cpi = this.LIZIZ;
        if (abstractC2246591Cpi != null && (viewLIZIZ = abstractC2246591Cpi.LIZIZ()) != null) {
            if (!z) {
                viewLIZIZ.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, viewLIZIZ);
                aLambdaS573S0200000_48.invoke();
                return;
            } else {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLIZIZ, "translationY", 0.0f, (-viewLIZIZ.getMeasuredHeight()) - UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()));
                objectAnimatorOfFloat.setDuration(300L);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1Cpk
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a.LIZ, viewLIZIZ);
                        aLambdaS573S0200000_48.invoke();
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a.LIZ, viewLIZIZ);
                        aLambdaS573S0200000_48.invoke();
                    }
                });
                objectAnimatorOfFloat.start();
                return;
            }
        }
        aLambdaS573S0200000_48.invoke();
    }
}
