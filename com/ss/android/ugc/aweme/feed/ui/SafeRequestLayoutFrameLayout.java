package com.ss.android.ugc.aweme.feed.ui;

import X.C03IG;
import X.C0XNL;
import X.C826710WOk;
import X.InterfaceC1236270iAQ;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.LayoutThreadCheckSetting;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class SafeRequestLayoutFrameLayout extends FrameLayout {
    public final Lazy a;

    private final Handler getMainHandler() {
        return (Handler) this.a.getValue();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        Object objInvoke;
        if (((Boolean) LayoutThreadCheckSetting.LIZ.getValue()).booleanValue() && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && isAttachedToWindow()) {
            if (C826710WOk.LIZ) {
                try {
                    Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1236270iAQ.class);
                    if (function0 != null) {
                        objInvoke = function0.invoke();
                    } else {
                        objInvoke = null;
                    }
                    if (!(objInvoke instanceof InterfaceC1236270iAQ)) {
                        objInvoke = null;
                    }
                    InterfaceC1236270iAQ interfaceC1236270iAQ = (InterfaceC1236270iAQ) objInvoke;
                    if (interfaceC1236270iAQ != null) {
                        interfaceC1236270iAQ.reportInfo("SafeRequestLayoutFrameLayout", ExceptionsKt__ExceptionsKt.stackTraceToString(new RuntimeException("ERROR: call Invalidate at child thread " + ThreadMethodProxy.currentThread())));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.SafeRequestLayoutFrameLayout", "requestLayout", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            getMainHandler().post(new Runnable() { // from class: X.0yzX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*android.widget.FrameLayout*/.requestLayout();
                }
            });
            return;
        }
        super.requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeRequestLayoutFrameLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy((SafeRequestLayoutFrameLayout$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.ui.SafeRequestLayoutFrameLayout$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SafeRequestLayoutFrameLayout$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.SafeRequestLayoutFrameLayout", "com_ss_android_ugc_aweme_feed_ui_SafeRequestLayoutFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafeRequestLayoutFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy((SafeRequestLayoutFrameLayout$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.ui.SafeRequestLayoutFrameLayout$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "SafeRequestLayoutFrameLayout$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(final View child, final View target) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (((Boolean) LayoutThreadCheckSetting.LIZ.getValue()).booleanValue() && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && isAttachedToWindow()) {
            if (C826710WOk.LIZ) {
                try {
                    Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1236270iAQ.class);
                    if (function0 != null) {
                        objInvoke = function0.invoke();
                    } else {
                        objInvoke = null;
                    }
                    if (!(objInvoke instanceof InterfaceC1236270iAQ)) {
                        objInvoke = null;
                    }
                    InterfaceC1236270iAQ interfaceC1236270iAQ = (InterfaceC1236270iAQ) objInvoke;
                    if (interfaceC1236270iAQ != null) {
                        interfaceC1236270iAQ.reportInfo("SafeRequestLayoutFrameLayout", ExceptionsKt__ExceptionsKt.stackTraceToString(new RuntimeException("ERROR: call Invalidate at child thread " + ThreadMethodProxy.currentThread())));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.SafeRequestLayoutFrameLayout", "onDescendantInvalidated", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            getMainHandler().post(new Runnable() { // from class: X.0yzW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    super/*android.widget.FrameLayout*/.onDescendantInvalidated(child, target);
                }
            });
            return;
        }
        super.onDescendantInvalidated(child, target);
    }
}
